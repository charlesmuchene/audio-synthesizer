#include <jni.h>
#include <memory>
#include "synthesizer.h"
#include "logger.h"

extern "C" {

JNIEXPORT jlong JNICALL
Java_com_charlesmuchene_synthesizer_domain_NativeWavetableSynthesizer_nativeCreate(JNIEnv *env,
                                                                                   jobject thiz) {
    auto synthesizer = std::make_unique<synthesizer::Synthesizer>();
    if (not synthesizer) {
        LOGD("Failed to create synthesizer instance");
        synthesizer.reset(nullptr);
    } else {
        LOGD("Created synthesizer instance at %p", synthesizer.get());
    }
    return reinterpret_cast<jlong>(synthesizer.release());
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
    } else {
        LOGD("Synthesizer not created.");
    }
}

JNIEXPORT void JNICALL
Java_com_charlesmuchene_synthesizer_domain_NativeWavetableSynthesizer_nativeStop(JNIEnv *env,
                                                                                 jobject thiz,
                                                                                 jlong handle) {
    auto* synthesizer = reinterpret_cast<synthesizer::Synthesizer*>(handle);
    if (synthesizer) {
        synthesizer->stop();
    } else {
        LOGD("Synthesizer not created.");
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
    LOGD("Synthesizer not created.");
    return false;
}

JNIEXPORT void JNICALL
Java_com_charlesmuchene_synthesizer_domain_NativeWavetableSynthesizer_nativeSetWavetable(
        JNIEnv *env, jobject thiz, jlong handle, jint wavetable) {
    auto* synthesizer = reinterpret_cast<synthesizer::Synthesizer*>(handle);
    if (synthesizer) {
        synthesizer->setWavetable(static_cast<synthesizer::Wavetable>(wavetable));
    } else {
        LOGD("Synthesizer not created.");
    }
}

JNIEXPORT void JNICALL
Java_com_charlesmuchene_synthesizer_domain_NativeWavetableSynthesizer_nativeSetFrequency(
        JNIEnv *env, jobject thiz, jlong handle, jfloat frequency_in_hz) {
    auto* synthesizer = reinterpret_cast<synthesizer::Synthesizer*>(handle);
    if (synthesizer) {
        synthesizer->setFrequency(static_cast<float>(frequency_in_hz));
    } else {
        LOGD("Synthesizer not created.");
    }
}

JNIEXPORT void JNICALL
Java_com_charlesmuchene_synthesizer_domain_NativeWavetableSynthesizer_nativeSetVolume(JNIEnv *env,
                                                                                      jobject thiz,
                                                                                      jlong handle,
                                                                                      jfloat volume_in_db) {
    auto* synthesizer = reinterpret_cast<synthesizer::Synthesizer*>(handle);
    if (synthesizer) {
        synthesizer->setVolume(static_cast<float>(volume_in_db));
    } else {
        LOGD("Synthesizer not created.");
    }
}

} // extern "C"