#include "oscillator.h"
#include <cmath>

namespace synthesizer {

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
