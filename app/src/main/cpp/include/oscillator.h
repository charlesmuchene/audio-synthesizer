#pragma once

#include "audio-source.h"

namespace synthesizer {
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