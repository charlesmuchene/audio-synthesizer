#include "synthesizer.h"
#include "logger.h"
#include "oscillator.h"
#include "oboe-player.h"

namespace synthesizer {

    namespace {
        constexpr const char *wavetableToString(Wavetable wavetable) {
            switch (wavetable) {
                case Wavetable::SINE:
                    return "Sine";
                case Wavetable::SQUARE:
                    return "Square";
                case Wavetable::SAWTOOTH:
                    return "Sawtooth";
                case Wavetable::TRIANGLE:
                    return "Triangle";
                case Wavetable::NOISE:
                    return "Noise";
            }
        }
    } // namespace

    Synthesizer::Synthesizer()
            : oscillator_{std::make_shared<A4Oscillator>(sampleRate)},
              player_{std::make_unique<OboePlayer>(oscillator_, sampleRate)} {}

    void Synthesizer::play() {
        const auto result = player_->play();
        if (result == 0) {
            isPlaying_ = true;
            LOGD("Playback started");
        } else {
            LOGD("Playback start failed with error code: %d", result);
        }
    }

    void Synthesizer::stop() {
        isPlaying_ = false;
        player_->stop();
        LOGD("Playback stopped");
    }

    bool Synthesizer::isPlaying() const {
        LOGD("Playback status: %s", isPlaying_ ? "true" : "false");
        return isPlaying_;
    }

    void Synthesizer::setWavetable(Wavetable wavetable) {
        wavetable_ = wavetable;
        LOGD("Wavetable set to: %s", wavetableToString(wavetable));
    }

    void Synthesizer::setFrequency(float frequencyInHz) {
        frequency_ = frequencyInHz;
        LOGD("Frequency set to: %f Hz", frequency_);
    }

    void Synthesizer::setVolume(float volumeIndB) {
        volume_ = volumeIndB;
        LOGD("Volume set to: %f dB", volume_);
    }

} // namespace synthesizer
