#ifndef SYNTHESIZER_LOGGER_H
#define SYNTHESIZER_LOGGER_H

#include <android/log.h>

#define LOG_TAG "Native-Synth"

#define LOGD(...) __android_log_print(ANDROID_LOG_DEBUG, LOG_TAG, __VA_ARGS__)

#endif //SYNTHESIZER_LOGGER_H
