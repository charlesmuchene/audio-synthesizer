#include "oboe-player.h"
#include <memory>
#include <utility>

namespace synthesizer {

OboePlayer::OboePlayer(std::shared_ptr<AudioSource> source, int sampleRate)
    : source_(std::move(source)), samplingRate_(sampleRate) {
}

OboePlayer::~OboePlayer() {
    OboePlayer::stop();
}

int32_t OboePlayer::play() {
    oboe::AudioStreamBuilder builder;
    const auto result = builder.setDirection(oboe::Direction::Output)
           ->setPerformanceMode(oboe::PerformanceMode::LowLatency)
           ->setSharingMode(oboe::SharingMode::Exclusive)
           ->setFormat(oboe::AudioFormat::Float)
           ->setChannelCount(channelCount)
           ->setSampleRate(samplingRate_)
           ->setDataCallback(this)
            ->openStream(stream_);

    if (result != oboe::Result::OK) {
        return static_cast<int32_t>(result);
    }

    const auto playResult = stream_->requestStart();
    return static_cast<int32_t>(playResult);
}

void OboePlayer::stop() {
    if (stream_) {
        stream_->stop();
        stream_->close();
        stream_.reset();
    }
    source_->onPlaybackStopped();
}

oboe::DataCallbackResult OboePlayer::onAudioReady(
    oboe::AudioStream *oboeStream,
    void *audioData,
    int32_t numFrames) {

    auto *floatData = reinterpret_cast<float *>(audioData);
    for (auto frame = 0; frame < numFrames; ++frame) {
        const auto sample = source_->getSample();
        for (auto channel = 0; channel < channelCount; ++channel) {
            floatData[frame * channelCount + channel] = sample;
        }
    }
    return oboe::DataCallbackResult::Continue;
}

}
