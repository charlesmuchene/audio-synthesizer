#pragma once

#include <mutex>
#include <memory>
#include "wavetable.h"
#include "audio-player.h"
#include "audio-source.h"
#include "wavetable-factory.h"
#include "oscillator.h"

namespace synthesizer {

    constexpr auto sampleRate = 48000; // 48kHz

    class Synthesizer {
    public:
        Synthesizer();
        ~Synthesizer();
        void play();

        void stop();

        [[nodiscard]] bool isPlaying() const;

        void setWavetable(Wavetable wavetable);

        void setFrequency(float frequencyInHz);

        void setVolume(float volumeIndB);

    private:
        std::mutex mutex_;
        std::atomic<bool> isPlaying_ = false;
        WavetableFactory factory_;
        Wavetable wavetable_ = Wavetable::SINE;
        float frequency_ = 440.0f;
        float volume_ = -53.33f;
        std::shared_ptr<WavetableOscillator> oscillator_;
        std::unique_ptr<AudioPlayer> player_;
    };

} // namespace synthesizer
