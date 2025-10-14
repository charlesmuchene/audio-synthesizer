#include <cmath>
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

        float dBtoAmp(float dB) {
            return std::pow(10.0f, dB / 20.0f);
        }
    } // namespace

    Synthesizer::Synthesizer()
            : oscillator_{
            std::make_shared<WavetableOscillator>(
                    factory_.getWavetable(wavetable_), sampleRate
            )},
              player_{std::make_unique<OboePlayer>(oscillator_, sampleRate)} {}

    Synthesizer::~Synthesizer() = default;

    void Synthesizer::play() {
        std::lock_guard<std::mutex> lock(mutex_);
        const auto result = player_->play();
        if (result == 0) {
            isPlaying_ = true;
            LOGD("Playback started");
        } else {
            LOGD("Playback start failed with error code: %d", result);
        }
    }

    void Synthesizer::stop() {
        std::lock_guard<std::mutex> lock(mutex_);
        player_->stop();
        isPlaying_ = false;
        LOGD("Playback stopped");
    }

    bool Synthesizer::isPlaying() const {
        return isPlaying_;
    }

    void Synthesizer::setWavetable(Wavetable wavetable) {
        if (wavetable != wavetable_) {
            wavetable_ = wavetable;
            const std::vector<float> &incomingWavetable = factory_.getWavetable(wavetable);
            oscillator_->setWavetable(incomingWavetable);
            LOGD("Listening to wavetable: %s", wavetableToString(wavetable));
        }
    }

    void Synthesizer::setFrequency(float frequencyInHz) {
        frequency_ = frequencyInHz;
        oscillator_->setFrequency(frequencyInHz);
    }

    void Synthesizer::setVolume(float volumeIndB) {
        const auto incomingAmplitude = dBtoAmp(volumeIndB);
        oscillator_->setAmplitude(incomingAmplitude);
    }

} // namespace synthesizer