# MyNotes – Android App Development Internship (Task 3)

## About the Project

MyNotes is an Android application developed using Kotlin and Jetpack Compose. Task 3 enhances the existing Notes application by integrating a public REST API to fetch and display dynamic data.

## Features

### My Notes
- Create new notes.
- View saved notes.
- Edit existing notes.
- Delete notes with confirmation.
- Store notes locally using Room Database.

### Explore Posts
- Fetch posts from the DummyJSON public API.
- Display post titles and descriptions dynamically.
- Show a loading indicator while fetching data.
- Display error messages when the API request fails.
- Retry fetching posts after an error.

## Technologies Used

- Kotlin
- Jetpack Compose
- Material 3
- Retrofit
- Gson
- Kotlin Coroutines
- ViewModel
- MVVM Architecture
- Repository Pattern
- Room Database
- DummyJSON API

## API Used

**API Provider:** DummyJSON

**Endpoint:** `https://dummyjson.com/posts`

The API provides sample posts in JSON format. Retrofit is used to make network requests, and Gson converts JSON responses into Kotlin data classes.

## Project Architecture

The API integration follows the MVVM architecture with a Repository layer:

1. **PostsScreen:** Displays posts and UI states.
2. **PostsViewModel:** Manages UI state and API requests.
3. **PostRepository:** Handles data retrieval.
4. **ApiService:** Defines the API endpoint.
5. **RetrofitInstance:** Configures Retrofit.
6. **Post and PostResponse:** Kotlin data classes for JSON parsing.

## Loading and Error Handling

The application handles three main API states:

- Loading: Displays a progress indicator.
- Success: Displays the fetched posts.
- Error: Displays an error message with a Retry button.

## Installation

1. Clone this repository.
2. Open the project in Android Studio.
3. Allow Gradle Sync to complete.
4. Connect an Android device or start an emulator.
5. Run the application.

## Developer

**Name:** Aditya Dhimmar

**GitHub:** https://github.com/adhimmar

## Repository

https://github.com/adhimmar/MyNotes-Task3

## Screenshots

### 1. My Notes Screen
![My Notes](screenshots/01-my-notes.png)

### 2. Explore Posts Screen
![Explore Posts](screenshots/02-explore-posts.jpeg)

### 3. API Loading State
![Loading State](screenshots/03-loading-state.jpeg)

### 4. API Error State
![Error State](screenshots/04-error-state.jpeg)

---

Developed as part of the MainCrafts Android App Development Internship – Task 3.
