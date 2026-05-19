# Wordle

A command-line Wordle game written in Java.

## Build

Compile the project into the `build` folder:

```bash
javac -d build WordleGame.java game/*.java io/*.java model/*.java
```

## Run

Start the game with a word index:

```bash
java -cp build WordleGame 0
```

`0` represents the index of the secret word in `wordle-words.txt`.

## Game Rules

- Guess the hidden 5-letter word in 6 attempts.
- After each guess:
  - Green letters are in the correct position.
  - Yellow letters exist in the word but are in the wrong position.
  - White letters are not in the word.
- Remaining available letters are displayed after each guess.
- If the word is not guessed after 6 attempts, the correct word is revealed.
- At the end of the game, you can view your game statistics.

## Files

- `wordle-words.txt` — list of possible words
- `stats.csv` — saved game statistics