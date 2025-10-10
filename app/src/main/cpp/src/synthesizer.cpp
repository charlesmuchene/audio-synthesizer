#include "synthesizer/synthesizer.h"
#include "synthesizer/logger.h"

namespace synthesizer {

    namespace {
        constexpr const char* wavetableToString(Wavetable wavetable) {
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

    void Synthesizer::play() {
        isPlaying_ = true;
        LOGD("Playback started");
    }

    void Synthesizer::stop() {
        isPlaying_ = false;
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

    void Synthesizer::setVolume(float volumeInDb) {
        volume_ = volumeInDb;
        LOGD("Volume set to: %f dB", volume_);
    }

} // namespace synthesizer
