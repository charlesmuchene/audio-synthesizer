#pragma once

#include <vector>

namespace synthesizer {
    enum class Wavetable;

    class WavetableFactory {
    public:
        std::vector<float> getWavetable(Wavetable wavetable);

    private:
        std::vector<float> sineWavetable_;
        std::vector<float> squareWavetable_;
        std::vector<float> sawtoothWavetable_;
        std::vector<float> triangleWavetable_;
        std::vector<float> noiseWavetable_;

        std::vector<float> sineWavetable();
        std::vector<float> squareWavetable();
        std::vector<float> sawtoothWavetable();
        std::vector<float> triangleWavetable();
        std::vector<float> noiseWavetable();

    };
}