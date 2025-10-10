#include "oboe-player.h"
#include <memory>

namespace synthesizer {

OboePlayer::OboePlayer(std::shared_ptr<AudioSource> source, int samplingRate)
    : source_(source), samplingRate_(samplingRate) {
}

OboePlayer::~OboePlayer() {
    stop();
}

int32_t OboePlayer::play() {
    oboe::AudioStreamBuilder builder;
    builder.setDirection(oboe::Direction::Output)
           ->setPerformanceMode(oboe::PerformanceMode::LowLatency)
           ->setSharingMode(oboe::SharingMode::Exclusive)
           ->setFormat(oboe::AudioFormat::Float)
           ->setChannelCount(channelCount)
           ->setSampleRate(samplingRate_)
           ->setDataCallback(this);

    oboe::Result result = builder.openStream(stream_);
    if (result != oboe::Result::OK) {
        return static_cast<int32_t>(result);
    }

    result = stream_->requestStart();
    return static_cast<int32_t>(result);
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

    auto *floatData = static_cast<float *>(audioData);
    for (int i = 0; i < numFrames; ++i) {
        floatData[i] = source_->getSample();
    }
    return oboe::DataCallbackResult::Continue;
}

}
