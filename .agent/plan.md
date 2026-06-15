# Project Plan

FloraFix AI Pro: An offline plant identification and pest detection app using on-device LLM. 
The app features:
1. Dashboard & Diary: View plant collection and care history.
2. Scan & Focus: Camera interface for plant and pest scanning.
3. Results Overview: Summary of plant ID, health, and care tips.
4. Bug Detailed View: Specific pest identification and comparison.
5. Care & Logging: Treatment steps and diary integration.
Targeting a minimal, elegant M3 design with vibrant colors. Completely offline.

## Project Brief

# FloraFix AI Pro - Project Brief

FloraFix AI Pro is a sophisticated, offline-first Android application designed for plant enthusiasts to identify species and detect pests using on-device machine learning. The app provides a seamless, vibrant experience for managing plant health without requiring an internet connection.

## Features
*   **Offline AI Scanning**: Real-time identification of plants and detection of pests/diseases using high-performance on-device machine learning models.
*   **Health Dashboard & Diary**: A centralized hub to view your plant collection and maintain a chronological history of care activities and scan results.
*   **Intelligent Results Overview**: Comprehensive summaries for every scan, including plant identification, health status scores, and immediate care recommendations.
*   **Pest Detailed View & Treatment**: Specialized interface for pest identification with side-by-side comparisons and actionable treatment steps to restore plant health.

## High-Level Tech Stack
*   **Language**: Kotlin
*   **UI Framework**: Jetpack Compose with Material Design 3 (M3)
*   **Architecture**: Clean Architecture with MVI/MVVM patterns
*   **Navigation**: Jetpack Navigation 3 (State-driven)
*   **Adaptive Strategy**: Compose Material Adaptive library for optimized layouts across different screen sizes.
*   **Asynchronous Processing**: Kotlin Coroutines and Flow
*   **On-Device AI**: AI Edge SDK (MediaPipe/TensorFlow Lite) for localized LLM and vision processing.

## Implementation Steps

### Task_1_Setup_Theme_Arch: Initialize the project with necessary dependencies (CameraX, MediaPipe/TFLite, Room, Navigation 3, Compose Material Adaptive), set up the Clean Architecture package structure, and implement a vibrant Material 3 theme with full Edge-to-Edge support.
- **Status:** COMPLETED
- **Updates:** Implemented the foundational setup including dependencies for CameraX, MediaPipe, Room, and Navigation 3. Established Clean Architecture package structure and a vibrant Material 3 theme with Edge-to-Edge support. Upgraded SDK to 37. Created adaptive app icon. Project builds successfully.
- **Acceptance Criteria:**
  - Dependencies are added to build.gradle.kts
  - Material 3 theme with vibrant colors is implemented
  - Edge-to-Edge is configured
  - Project structure follows Clean Architecture patterns

### Task_2_Camera_AI_Integration: Implement the Camera interface using CameraX and integrate the AI Edge SDK (MediaPipe/TFLite) for offline-first plant identification and pest detection.
- **Status:** COMPLETED
- **Updates:** Implemented the Camera interface using CameraX and integrated MediaPipe Tasks-Vision Image Classifier for offline plant/pest identification. Real-time classification is functional with a "Scanner" route. Added "ON-DEVICE AI" badge and results overlay. Project builds and camera preview works.
- **Acceptance Criteria:**
  - Camera preview is functional
  - On-device AI model identifies plants and pests without internet
  - Detection results are passed to the UI layer

### Task_3_UI_Features_Persistence: Develop the Dashboard, Diary, Results Overview, Bug Detailed View, and Care & Logging screens using Jetpack Compose and Navigation 3. Implement Room database for persistent local storage of plant data and care history.
- **Status:** COMPLETED
- **Updates:** Developed the Dashboard, Diary, Results Overview, Bug Detailed View, and Care & Logging screens using Jetpack Compose and Navigation 3. Implemented a robust Room database for persistent local storage of plant data and care history. Established type-safe routing and state-driven navigation. Final build is successful and the app is fully functional and stable.
- **Acceptance Criteria:**
  - Dashboard and Diary screens display stored data
  - Navigation between all screens works using Navigation 3
  - Care logging and scan results are saved to the Room database
  - UI follows Material 3 guidelines and adaptive layouts

### Task_4_Finalization_Run_Verify: Create an adaptive app icon, perform a final UI polish for responsiveness, and conduct a comprehensive run to verify app stability and alignment with the project brief.
- **Status:** IN_PROGRESS
- **Updates:** User feedback received:
1. Scanner needs a manual capture button.
2. Dashboard needs tabs (e.g., Collection, Diary).
3. Need better collection organization.
4. Plant name must be clearly identified.
5. Accuracy issue: App often reports pests on healthy plants.

Refining implementation to include a capture button, dashboard tabs, improved detection logic (handling healthy plants better), and clearer plant identification.
- **Acceptance Criteria:**
  - Adaptive app icon is present
  - Application builds and runs without crashes
  - All features (Scan, Diary, Results) work offline
  - UI is verified for Material 3 fidelity and responsiveness
  - Build pass and all existing tests pass
- **StartTime:** 2026-06-16 09:11:38 IST

