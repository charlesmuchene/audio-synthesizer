#pragma once

#include <cstdint>

namespace synthesizer {

    class AudioPlayer {
    public:
        AudioPlayer() = default;
        virtual ~AudioPlayer() = default;

        virtual int32_t play() = 0;
        virtual void stop() = 0;
    };

} // namespace synthesizer
