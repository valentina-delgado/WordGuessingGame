# Word Game (Java)

A command-line implementation of the popular word-guessing game Wordle, built in Java with color-coded feedback.

## Features

- **Three difficulty levels**: Easy, Medium, and Hard word lists
- **Color-coded feedback**:
  - 🟩 Green = Correct letter in correct position
  - 🟨 Yellow = Correct letter in wrong position
  - ⬜ White = Letter not in word
- **6 attempts** to guess the 5-letter word
- **Input validation** to ensure valid guesses
- **Replay option** to play multiple rounds

## How to Play

1. Choose your difficulty level (easy/medium/hard)
2. Enter a 5-letter word guess
3. Use the color feedback to refine your next guess
4. Win by guessing the word within 6 attempts

## Requirements

- Java 8 or higher
- Terminal with ANSI color support (works on macOS, Linux, and modern Windows terminals)

## Game Rules

- You have **6 tries** to guess the 5-letter word
- After each guess, letters change color to show how close you are:
  - **Green**: Letter is correct and in the right position
  - **Yellow**: Letter is in the word but in the wrong position
  - **White**: Letter is not in the word at all

## Example Gameplay
```
Pick difficulty (easy/medium/hard): medium

RULES:
 - You have 6 tries to guess the 5-letter word
 - The color of the letter will change to indicate how close your guess was:
    - Green = Letter is in the word and in the correct spot
    - Yellow = Letter is in the word but in the wrong spot
    - White = Letter is not in the word

-------------------
   |   |   |   |  
-------------------
   |   |   |   |  
-------------------

What's your guess?: PIANO
```

## Project Structure
```
word-java/
├── WordGame.java    # Main game implementation
└── README.md        # This file
```

## Future Improvements

- Add word validation against dictionary
- Track statistics (win rate, guess distribution)
- Add hard mode (must use revealed hints)
- Expand word lists

## Author

Valentina - Northeastern University CS & Music Technology Student
