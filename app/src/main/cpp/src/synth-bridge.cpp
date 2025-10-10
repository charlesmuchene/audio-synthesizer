#include <jni.h>
#include <memory>
#include "synthesizer/synthesizer.h"
#include "synthesizer/logger.h"

namespace {
    constexpr synthesizer::Wavetable toWavetable(int wavetable) {
        switch (wavetable) {
            case 0:
                return synthesizer::Wavetable::SINE;
            case 1:
                return synthesizer::Wavetable::SQUARE;
            case 2:
                return synthesizer::Wavetable::SAWTOOTH;
            case 3:
                return synthesizer::Wavetable::TRIANGLE;
            case 4:
                return synthesizer::Wavetable::NOISE;
            default:
                return synthesizer::Wavetable::SINE;
        }
    }
} // namespace

extern "C" {

JNIEXPORT jlong JNICALL
Java_com_charlesmuchene_synthesizer_domain_NativeWavetableSynthesizer_nativeCreate(JNIEnv *env,
                                                                                   jobject thiz) {
    auto synthesizer_ptr = std::make_unique<synthesizer::Synthesizer>();
    LOGD("Created synthesizer instance at %p", synthesizer_ptr.get());
    return reinterpret_cast<jlong>(synthesizer_ptr.release());
}

JNIEXPORT void JNICALL
Java_com_charlesmuchene_synthesizer_domain_NativeWavetableSynthesizer_nativeDestroy(JNIEnv *env,
                                                                                    jobject thiz,
                                                                                    jlong handle) {
    auto* synthesizer = reinterpret_cast<synthesizer::Synthesizer*>(handle);
    if (synthesizer) {
        LOGD("Destroying synthesizer instance at %p", synthesizer);
        delete synthesizer;
    }
}

JNIEXPORT void JNICALL
Java_com_charlesmuchene_synthesizer_domain_NativeWavetableSynthesizer_nativePlay(JNIEnv *env,
                                                                                 jobject thiz,
                                                                                 jlong handle) {
    auto* synthesizer = reinterpret_cast<synthesizer::Synthesizer*>(handle);
    if (synthesizer) {
        synthesizer->play();
    }
}

JNIEXPORT void JNICALL
Java_com_charlesmuchene_synthesizer_domain_NativeWavetableSynthesizer_nativeStop(JNIEnv *env,
                                                                                 jobject thiz,
                                                                                 jlong handle) {
    auto* synthesizer = reinterpret_cast<synthesizer::Synthesizer*>(handle);
    if (synthesizer) {
        synthesizer->stop();
    }
}

JNIEXPORT jboolean JNICALL
Java_com_charlesmuchene_synthesizer_domain_NativeWavetableSynthesizer_nativeIsPlaying(JNIEnv *env,
                                                                                      jobject thiz,
                                                                                      jlong handle) {
    auto* synthesizer = reinterpret_cast<synthesizer::Synthesizer*>(handle);
    if (synthesizer) {
        return synthesizer->isPlaying();
    }
    return false;
}

JNIEXPORT void JNICALL
Java_com_charlesmuchene_synthesizer_domain_NativeWavetableSynthesizer_nativeSetWavetable(
        JNIEnv *env, jobject thiz, jlong handle, jint wavetable) {
    auto* synthesizer = reinterpret_cast<synthesizer::Synthesizer*>(handle);
    if (synthesizer) {
        synthesizer->setWavetable(toWavetable(wavetable));
    }
}

JNIEXPORT void JNICALL
Java_com_charlesmuchene_synthesizer_domain_NativeWavetableSynthesizer_nativeSetFrequency(
        JNIEnv *env, jobject thiz, jlong handle, jfloat frequency_in_hz) {
    auto* synthesizer = reinterpret_cast<synthesizer::Synthesizer*>(handle);
    if (synthesizer) {
        synthesizer->setFrequency(frequency_in_hz);
    }
}

JNIEXPORT void JNICALL
Java_com_charlesmuchene_synthesizer_domain_NativeWavetableSynthesizer_nativeSetVolume(JNIEnv *env,
                                                                                      jobject thiz,
                                                                                      jlong handle,
                                                                                      jfloat volume_in_db) {
    auto* synthesizer = reinterpret_cast<synthesizer::Synthesizer*>(handle);
    if (synthesizer) {
        synthesizer->setVolume(volume_in_db);
    }
}

} // extern "C"