#pragma once

namespace synthesizer {

    class AudioSource {
    public:
        AudioSource() = default;
        virtual ~AudioSource() = default;

        virtual float getSample() = 0;
        virtual void onPlaybackStopped() = 0;
    };

} // namespace synthesizer
