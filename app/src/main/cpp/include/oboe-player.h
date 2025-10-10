#pragma once

#include <oboe/Oboe.h>
#include "audio-player.h"
#include "audio-source.h"

namespace synthesizer {

class OboePlayer : public oboe::AudioStreamDataCallback, public AudioPlayer {
public:
    static constexpr auto channelCount = oboe::ChannelCount::Mono;

    OboePlayer(std::shared_ptr<AudioSource>, int samplingRate);
    ~OboePlayer() override;

    int32_t play() override;
    void stop() override;

    oboe::DataCallbackResult onAudioReady(
        oboe::AudioStream *oboeStream,
        void *audioData,
        int32_t numFrames) override;

private:
    std::shared_ptr<oboe::AudioStream> stream_;
    std::shared_ptr<AudioSource> source_;
    int samplingRate_;
};

}
