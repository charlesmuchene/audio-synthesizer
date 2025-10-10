# Audio Synthesizer

This is a simple wavetable synthesizer application for Android. It allows users to generate audio tones by selecting different waveforms and adjusting their properties like frequency and volume.

## Features

*   **Playback Control:** Start and stop the audio output.
*   **Pitch Adjustment:** Control the frequency of the generated tone using a slider.
*   **Volume Control:** Adjust the output volume.
*   **Wavetable Selection:** Choose from different waveforms (e.g., Sine, Square, Sawtooth) to change the timbre of the sound.

## Tech Stack

<img src="tech.png" alt="Tech Stack" style="border-radius: 15px;">

*   **Kotlin:** The primary programming language.
*   **Jetpack Compose:** For building the user interface declaratively.
*   **ViewModel & State Hoisting:** To manage UI state and business logic.
*   **Kotlin Coroutines:** For handling background tasks like audio generation.
*   **Timber:** For robust logging.

## Project Structure

The project follows a clean architecture pattern, with the code organized into the following main packages:

*   `domain`: Contains the core synthesizer logic.
*   `models`: Defines the data structures, such as `Wavetable`.
*   `ui`: Contains all the Jetpack Compose UI elements, separated into `panels`, `stateholder`, and `theme`.

## License

This project is licensed under the Apache License, Version 2.0. See the [LICENSE](LICENSE) file for details.
