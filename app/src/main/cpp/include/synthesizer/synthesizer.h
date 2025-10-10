#ifndef SYNTHESIZER_SYNTHESIZER_H
#define SYNTHESIZER_SYNTHESIZER_H

namespace synthesizer {

    enum class Wavetable {
        SINE,
        SQUARE,
        SAWTOOTH,
        TRIANGLE,
        NOISE
    };

    class Synthesizer {
    public:
        void play();

        void stop();

        [[nodiscard]] bool isPlaying() const;

        void setWavetable(Wavetable wavetable);

        void setFrequency(float frequencyInHz);

        void setVolume(float volumeInDb);

    private:
        bool isPlaying_ = false;
        Wavetable wavetable_ = Wavetable::SINE;
        float frequency_ = 440.0f;
        float volume_ = 0.0f;
    };

} // namespace synthesizer

#endif //SYNTHESIZER_SYNTHESIZER_H
