#include "wavetable-factory.h"

#include <cmath>
#include <random>
#include "wavetable.h"

namespace {
    constexpr int kDefaultWavetableSize = 2048;
}

namespace synthesizer {

    std::vector<float> WavetableFactory::getWavetable(Wavetable wavetable) {
        switch (wavetable) {
            case Wavetable::SINE:
                return sineWavetable();
            case Wavetable::SQUARE:
                return squareWavetable();
            case Wavetable::SAWTOOTH:
                return sawtoothWavetable();
            case Wavetable::TRIANGLE:
                return triangleWavetable();
            case Wavetable::NOISE:
                return noiseWavetable();
        }
    }

    std::vector<float> WavetableFactory::sineWavetable() {
        if (sineWavetable_.empty()) {
            sineWavetable_.resize(kDefaultWavetableSize);
            for (auto i = 0; i < kDefaultWavetableSize; ++i) {
                sineWavetable_[i] = std::sin(2.0f * M_PI * static_cast<float>(i) / kDefaultWavetableSize);
            }
        }
        return sineWavetable_;
    }

    std::vector<float> WavetableFactory::squareWavetable() {
        if (squareWavetable_.empty()) {
            squareWavetable_.resize(kDefaultWavetableSize);
            for (auto i = 0; i < kDefaultWavetableSize; ++i) {
                if (i < kDefaultWavetableSize / 2) {
                    squareWavetable_[i] = 1.0f;
                } else {
                    squareWavetable_[i] = -1.0f;
                }
            }
        }
        return squareWavetable_;
    }

    std::vector<float> WavetableFactory::sawtoothWavetable() {
        if (sawtoothWavetable_.empty()) {
            sawtoothWavetable_.resize(kDefaultWavetableSize);
            for (auto i = 0; i < kDefaultWavetableSize; ++i) {
                sawtoothWavetable_[i] = 2.0f * (static_cast<float>(i) / kDefaultWavetableSize) - 1.0f;
            }
        }
        return sawtoothWavetable_;
    }

    std::vector<float> WavetableFactory::triangleWavetable() {
        if (triangleWavetable_.empty()) {
            triangleWavetable_.resize(kDefaultWavetableSize);
            for (auto i = 0; i < kDefaultWavetableSize; ++i) {
                triangleWavetable_[i] = 2.0f * (fabs(2.0f * (static_cast<float>(i) / kDefaultWavetableSize) - 1.0f)) - 1.0f;
            }
        }
        return triangleWavetable_;
    }

    std::vector<float> WavetableFactory::noiseWavetable() {
        if (noiseWavetable_.empty()) {
            noiseWavetable_.resize(kDefaultWavetableSize);
            std::random_device randomDevice;
            std::mt19937 generator(randomDevice());
            std::uniform_real_distribution<float> distribution(-1.0f, 1.0f);
            for (auto i = 0; i < kDefaultWavetableSize; ++i) {
                noiseWavetable_[i] = distribution(generator);
            }
        }
        return noiseWavetable_;
    }

}