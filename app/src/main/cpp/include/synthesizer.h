#pragma once
#include <memory>
#include "audio-player.h"
#include "audio-source.h"

namespace synthesizer {

    enum class Wavetable {
        SINE,
        SQUARE,
        SAWTOOTH,
        TRIANGLE,
        NOISE
    };

    constexpr auto sampleRate = 48000; // 48kHz

    class Synthesizer {
    public:
        Synthesizer();
        void play();

        void stop();

        [[nodiscard]] bool isPlaying() const;

        void setWavetable(Wavetable wavetable);

        void setFrequency(float frequencyInHz);

        void setVolume(float volumeIndB);

    private:
        bool isPlaying_ = false;
        Wavetable wavetable_ = Wavetable::SINE;
        float frequency_ = 440.0f;
        float volume_ = -53.33f;
        std::shared_ptr<AudioSource> oscillator_;
        std::unique_ptr<AudioPlayer> player_;
    };

} // namespace synthesizer
