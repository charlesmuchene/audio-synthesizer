# Sets the minimum CMake version required for this project.
cmake_minimum_required(VERSION 3.18.1)

# Declares the project name.
project("synthesizer")

# Find and configure the Oboe library.
find_package(oboe REQUIRED CONFIG)

# Creates and names a library, sets it as either STATIC
# or SHARED, and provides the relative paths to its source code.
add_library(synthesizer SHARED
        src/oscillator.cpp
        src/oboe-player.cpp
        src/synthesizer.cpp
        src/wavetable-factory.cpp
        src/synth-bridge.cpp)

# Add the include directory.
target_include_directories(synthesizer PUBLIC include)

# Specifies libraries CMake should link to your target library.
target_link_libraries(synthesizer
        android
        log
        oboe::oboe)
