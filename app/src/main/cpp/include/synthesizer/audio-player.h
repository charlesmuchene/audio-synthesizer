#pragma once

namespace synthesizer {

    class AudioPlayer {
    public:
        AudioPlayer() = default;
        virtual ~AudioPlayer() = default;

        virtual void play() = 0;
        virtual void stop() = 0;
    };

} // namespace synthesizer
