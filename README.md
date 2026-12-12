# 2048

The classic 2048 puzzle for Android, written in Kotlin without any game engine or third-party libraries. Built during the Android course at GITA Academy.

## Screenshots

| Menu | Game | Tile colors | Game over |
| --- | --- | --- | --- |
| <img src="screenshots/home.png" width="200"> | <img src="screenshots/game.png" width="200"> | <img src="screenshots/tiles.png" width="200"> | <img src="screenshots/game_over.png" width="200"> |

## Features

- 4×4 board controlled with swipe gestures in four directions
- Tiles with equal values merge and add to the score; a new tile appears after every move
- Undo for the last move
- Current score and best score, with the best score saved between launches
- The board is saved when you leave the app, so an unfinished game continues where it stopped
- Game-over dialog with restart and home buttons
- Every tile value has its own color; digits shrink for large numbers
- Dark theme, vector icons and an adaptive launcher icon drawn for this app
- Menu shows the best score

## Tech stack

- Kotlin
- Custom swipe detection with `OnTouchListener`
- `SharedPreferences` for the saved board and the record
- AndroidX AppCompat, Material Components, ConstraintLayout

## Project structure

| File | Purpose |
| --- | --- |
| `repository/AppRepository.kt` | Game logic: the 4×4 matrix, moves in four directions, merging, game-over check, save/restore |
| `PlayActivity.kt` | Game screen: renders the matrix and handles swipes |
| `MainActivity.kt` | Menu with the best score |
| `settings/Settings.kt` | `SharedPreferences` wrapper |
| `utils/MyTouchListener.kt` | Detects the swipe direction |
| `utils/BackgroundUtil.kt` | Maps tile values to background, text color and text size |

## Build and run

Application id: `uz.bakhrom.game2048`.

Requirements: Android Studio, JDK 17, Android SDK 33. Min SDK is 24.

```bash
git clone https://github.com/bakhromDeveloper/2048.git
cd 2048
./gradlew installDebug
```

## Author

Bakhrom Primqulov — [bakhromdeveloper.github.io](https://bakhromdeveloper.github.io)
