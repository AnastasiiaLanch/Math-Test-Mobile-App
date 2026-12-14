# Math_test

Coursework project: Android app for testing school students in mathematics.

## What the app does

- Menu with three sections: Test, Theory, Add results.
- Choose a grade: 5, 7, 9 or 11.
- Each test has 10 questions with 4 answer options.
- 30 seconds for the test; when time is over, the result is shown.
- Score is 10% per correct answer.
- At the end the app shows the score and the best result for the grade.
- Results are stored in SQLite (name and year), they can be added, edited and deleted.

## Project structure

    app/src/main/java/com/example/project3/
      Introduction.java       - menu
      choise1.java            - grade selection
      fifth.java              - test for grade 5
      seven.java              - test for grade 7
      MainActivity10.java     - test for grade 9
      eleven.java             - test for grade 11
      BaseTestActivity.java   - common test logic (timer, questions, score)
      Finish.java             - result screen
      MainActivity2.java      - theory (WebView)
      MainActivity.java       - list of results (SQLite)
      UserActivity.java       - add / edit / delete result
      DatabaseHelper.java     - SQLite database

## Technologies

- Java, Android Studio
- SQLite (table users: _id, name, year)
- SharedPreferences for the best score
- minSdk 24, targetSdk 34
- Gradle 8.2, Android Gradle Plugin 8.1.2

## How to run

1. Open the Math_test folder in Android Studio.
2. Wait for Gradle sync (use JDK 17 or 21 for Gradle).
3. Run the app on an emulator or a phone.

