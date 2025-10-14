#pragma once

#include <vector>
#include "audio-source.h"

namespace synthesizer {

    class WavetableOscillator : public AudioSource {

    public:
        WavetableOscillator() = default;
        WavetableOscillator(std::vector<float> wavetable, float sampleRate);

        float getSample() override;
        void onPlaybackStopped() override;

        virtual void setFrequency(float incomingFrequency);
        virtual void setAmplitude(float incomingAmplitude);
        virtual void setWavetable(const std::vector<float>& incomingWavetable);

    private:
        float interpolateLinearly() const;
        void swapWavetableIfNecessary();

        float index = 0.f;
        float sampleRate;
        std::vector<float> wavetable;
        std::atomic<float> amplitude{1.f};
        std::atomic<float> indexIncrement{0.f};

        std::vector<float> wavetableToSwap;
        std::atomic<bool> swapWavetable{false};
        std::atomic<bool> wavetableSwapInProgress{false};

    };

    class A4Oscillator : public AudioSource {
    public:
        explicit A4Oscillator(float sampleRate);
        float getSample() override;
        void onPlaybackStopped() override;

    private:
        float phase_{0.f};
        float phaseIncrement_{0.f};
    };
}