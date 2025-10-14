#include "oscillator.h"
#include <cmath>

namespace synthesizer {

    WavetableOscillator::WavetableOscillator(std::vector<float> wavetable, float sampleRate)
            : sampleRate(sampleRate), wavetable(std::move(wavetable)) {}

    float WavetableOscillator::getSample() {
        swapWavetableIfNecessary();

        index = std::fmod(index, static_cast<float>(wavetable.size()));
        const auto sample = interpolateLinearly();
        index += indexIncrement;
        return sample * amplitude;
    }

    float WavetableOscillator::interpolateLinearly() const {
        const auto truncatedIndex = static_cast<typename decltype(wavetable)::size_type>(index);
        const auto nextIndex = (truncatedIndex + 1u) % wavetable.size();
        const auto nextIndexWeight = index - static_cast<float>(truncatedIndex);
        return wavetable[nextIndex] * nextIndexWeight + (1.f - nextIndexWeight) * wavetable[truncatedIndex];
    }

    void WavetableOscillator::setWavetable(const std::vector<float> &incomingWavetable) {
        swapWavetable.store(false, std::memory_order_release);
        // wait for previous swap to finish if oscillator is playing
        while(wavetableSwapInProgress.load(std::memory_order_acquire)) {} // live-lock
        wavetableToSwap = incomingWavetable;
        swapWavetable.store(true, std::memory_order_release);
    }

    void WavetableOscillator::swapWavetableIfNecessary() {
        // called in the audio thread: we cannot use locks
        wavetableSwapInProgress.store(true, std::memory_order_release);
        if (swapWavetable.load(std::memory_order_acquire)) {
            wavetable.swap(wavetableToSwap);
            swapWavetable.store(false, std::memory_order_relaxed);
        }
        wavetableSwapInProgress.store(false, std::memory_order_release);
    }

    void WavetableOscillator::setFrequency(float incomingFrequency) {
        indexIncrement = incomingFrequency * static_cast<float>(wavetable.size()) / static_cast<float>(sampleRate);
    }

    void WavetableOscillator::setAmplitude(float incomingAmplitude) {
        amplitude.store(incomingAmplitude);
    }

    void WavetableOscillator::onPlaybackStopped() {
        index = 0.f;
    }

    /* ---------------------440Hz---------------------- */

    constexpr float kFrequency = 440.0;
    constexpr float kPI = M_PI;
    constexpr float kTwoPi = kPI * 2;

    A4Oscillator::A4Oscillator(float sampleRate) {
        // convert kFreq to digital frequency
        phaseIncrement_ = kFrequency * kTwoPi / static_cast<float>(sampleRate);
    }

    float A4Oscillator::getSample() {
        const auto sample = .5f * sin(phase_);
        phase_ += phaseIncrement_;
        if (phase_ > kTwoPi) {
            phase_ -= kTwoPi;
        }
        return sample;
    }

    void A4Oscillator::onPlaybackStopped() {
        phase_ = 0;
    }
}
