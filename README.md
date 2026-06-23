# life-hack-or-myth
An Android flashcard quiz application that challenges users to identify whether common statements are Life Hacks or Myths. The app features interactive questions, score tracking, answer review, and a user-friendly interface built with Kotlin and Android Studio.

# Life Hack or Urban Myth? 🎯

A native Android flashcard game that helps users distinguish between genuine productivity tips and viral urban myths. Test your common sense, learn useful real-world shortcuts, and see how well you can spot the myths!

## 📱 App Overview

**Life Hack or Urban Myth?** is an interactive educational app that presents users with statements about life hacks and productivity tips. Users must decide whether each statement is a genuine hack (True) or an urban myth (False). The app provides instant feedback, tracks scores, and includes a comprehensive review section for learning.

### Key Features
- ✅ **Welcome Screen** - Engaging introduction with start button
- ✅ **Flashcard System** - Question-and-answer format with immediate feedback
- ✅ **Score Tracking** - Real-time score counter with personalized feedback
- ✅ **Review Section** - Comprehensive review of all questions and explanations
- ✅ **Progress Tracking** - Visual indication of progress through quiz
- ✅ **Responsive Design** - Optimized for various Android devices

## 🎮 User Flows

### Welcome Screen
- Brief app description and welcome message
- "Start" button to begin the quiz
- Engaging UI with app branding

### Flashcard Question Screen
- Display hack/myth statement
- Two answer buttons: "Hack (True)" and "Myth (False)"
- Immediate feedback on answer correctness
- Explanation of why the answer is correct/incorrect
- "Next" button to proceed to the next question
- Progress indicator (e.g., "Question 3 of 10")

### Score Screen
- Total number of correct answers
- Personalized feedback based on score:
  - **9-10 Correct**: "Master Hacker! 🏆 You're a pro at spotting myths!"
  - **7-8 Correct**: "Great Job! 👏 You know your stuff!"
  - **5-6 Correct**: "Good Effort! 📚 Keep learning!"
  - **Below 5**: "Stay Safe Online! 💡 Time to practice more!"
- "Review" button to view all questions with correct answers
- "Restart" button to retake the quiz

### Review Screen
- List of all questions with user's answers
- Correct answers highlighted
- Detailed explanations for each question
- "Back to Home" button

## 🛠️ Design Considerations

### Architecture
- **MVVM Pattern**: Separation of concerns with ViewModel for state management
- **Navigation**: Fragment-based navigation for smooth transitions
- **Data Management**: QuestionData object containing all quiz questions
- **Logging**: Comprehensive logging for debugging and code understanding

### UI/UX Principles
- **Clarity**: Clear, readable text with good contrast
- **Feedback**: Immediate visual and textual feedback for user actions
- **Accessibility**: Large touch targets, readable fonts
- **Engagement**: Gamification elements (scores, personalized messages)
- **Consistency**: Uniform design language throughout the app

### Technical Stack
- **Language**: Kotlin
- **Framework**: Android Studio & AndroidX
- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 34 (Android 14)

## 📋 Question Database

The app includes 10 engaging questions covering various life hacks and myths:

1. **Drinking water before bed helps you sleep better** - Myth
2. **Putting your phone in the freezer will speed it up** - Myth
3. **Cold water can help you lose weight by burning more calories** - Hack
4. **Cracking your knuckles causes arthritis** - Myth
5. **Eating chocolate makes you happy due to endorphin release** - Hack
6. **You only use 10% of your brain** - Myth
7. **Sleeping with your feet elevated reduces fatigue** - Hack
8. **Energy drinks are healthier than coffee** - Myth
9. **Writing things down helps you remember them** - Hack
10. **Multitasking makes you more productive** - Myth

## 🔄 GitHub & GitHub Actions Integration

### Version Control
- Repository initialized with README
- Regular commits tracking development progress
- Meaningful commit messages describing changes
- Branches for feature development where applicable

### Automated Testing & Building
- GitHub Actions workflow configured for automated builds
- Runs tests on every push and pull request
- Builds APK automatically for Android deployment
- Actions configuration: `.github/workflows/build.yml`

**Workflow Features:**
- Gradle build and test execution
- Lint checks for code quality
- APK generation
- Build artifacts available for download

# 📁 Project Structure

```text
life-hack-or-myth/
│
├── app/
│   ├── src/main/
│   │   ├── java/com/example/lifehackmyth/
│   │   │   ├── MainActivity.kt            # Entry point
│   │   │   │
│   │   │   ├── ui/
│   │   │   │   ├── WelcomeFragment.kt     # Welcome screen
│   │   │   │   ├── FlashcardFragment.kt   # Question display
│   │   │   │   ├── ScoreFragment.kt       # Results screen
│   │   │   │   └── ReviewFragment.kt      # Review section
│   │   │   │
│   │   │   └── data/
│   │   │       └── QuestionData.kt        # Question database
│   │   │
│   │   ├── res/
│   │   │   ├── layout/                    # XML layouts
│   │   │   ├── values/                    # Strings, colors, dimensions
│   │   │   └── drawable/                  # Images and icons
│   │   │
│   │   └── AndroidManifest.xml
│   │
│   └── build.gradle
│
├── .github/
│   └── workflows/
│       └── build.yml                      # GitHub Actions workflow
│
├── README.md
│
└── build.gradle                           # Project-level Gradle file
```

## Structure Overview

### MainActivity.kt

Acts as the application's entry point and hosts all fragments.

### UI Package

* **WelcomeFragment.kt** – Displays the welcome screen and starts the quiz.
* **FlashcardFragment.kt** – Presents Life Hack or Myth questions.
* **ScoreFragment.kt** – Displays the user's final score.
* **ReviewFragment.kt** – Shows correct answers and explanations.

### Data Package

* **QuestionData.kt** – Stores quiz questions, answers, and explanations.

### Resources (res)

* **layout/** – XML files defining screen layouts.
* **values/** – Application strings, colors, and dimensions.
* **drawable/** – Images, icons, and background resources.

### GitHub Workflow

* **build.yml** – Automates project builds and testing using GitHub Actions.

### Gradle Files

* **app/build.gradle** – Module-level dependencies and configurations.
* **build.gradle** – Project-level build configuration.

```
```

## 🚀 Getting Started

### Prerequisites
- Android Studio (Latest version)
- Kotlin plugin
- Android SDK 24 or higher

### Installation & Setup
1. Clone the repository:
   ```bash
   git clone https://github.com/xihlovoneolbaloyi-ship-it/life-hack-or-myth.git
   cd life-hack-or-myth

Open the project in Android Studio

Build the project:

bash
./gradlew build
Run the app on an emulator or device:

bash
./gradlew installDebug
🧪 Testing
Manual Testing Checklist
✅ Welcome screen displays correctly and "Start" button navigates to quiz
✅ Questions display one at a time with proper formatting
✅ Answer buttons work and provide correct feedback
✅ Score counter increments correctly
✅ All 10 questions display in sequence
✅ Score screen shows correct total and personalized message
✅ Review screen displays all questions and answers
✅ Restart functionality resets quiz
✅ App handles screen rotation gracefully
✅ Text is readable and UI is responsive
Automated Testing
GitHub Actions runs on every commit:

Gradle build tests
Lint checks
APK generation
Build artifacts available for download
📊 Code Quality & Logging
Logging Implementation
The app uses Android's Log class with appropriate log levels:

Log.D (Debug): Function entry/exit, variable values
Log.I (Info): User interactions, screen transitions
Log.W (Warning): Unexpected conditions
Log.E (Error): Exceptions and errors
Example:

Kotlin
Log.d("FlashcardFragment", "User answered: ${selectedAnswer}")
Log.i("ScoreFragment", "Quiz completed with score: $totalScore")
Code Comments
Clear inline comments explaining logic
Function documentation with purpose and parameters
Complex algorithms explained step-by-step
References to external resources where applicable
🎥 Video Presentation
A comprehensive video presentation demonstrating all app features is available here: Life Hack or Myth - App Walkthrough (Link to be added after recording)

Video Contents:

App installation and startup
Welcome screen interaction
Flashcard quiz gameplay
Answer feedback system
Score calculation and display
Review feature walkthrough
Code highlights and explanation
📝 Submission Details
This project includes:

✅ Complete Kotlin source code - Fully commented and referenced
✅ GitHub repository - Version controlled with regular commits
✅ README.md - Comprehensive documentation (this file)
✅ GitHub Actions workflow - Automated builds and testing
✅ Code logging - Demonstrates understanding with Debug/Info logs
✅ Video presentation - Showcasing all features (to be added)
🔗 Repository Link
GitHub Repository: life-hack-or-myth

📄 License
This project is created for educational purposes.

Created by: xihlovoneolbaloyi-ship-it
Date: June 2026
Status: In Development 
