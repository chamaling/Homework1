## Overview
This project solves the Prithee problem by breaking
it down into three main components, Main, SonnetGame, and
SonnetUtils. The game is initiated, a random word is chosen from the sonnet string,
and a prompt is given asking for the word, and it repeats until 3 are right
or 3 are wrong.

### Main
Main serves as the driver of the game, it takes SonnetGame and initiates it
with the start() method, bringing the game into fruition.

### SonnetGame
This is the class that lets games be instantiated. The start method puts the user into
a loop until the game is over, prompting word guesses with the sonnet provided. This is all done
with the help of SonnetUtils, a utility class helper.

### SonnetUtils
The "brains" that helps support SonnetGame, with methods that can convert words to underscores
to bake in the "mystery aspect" and also truncate words to allow a sort of guessing game to predict the
upcoming word.

## How to Run
In order to run, run the Main.java file which acts
as the driver for the game, then it will initiate
the game for an END_COUNT amount of times (which is
on default 3 as seen in SonnetGame.java).

## Testing
Tests are located in /src/test. I used JUnit 5
in order to test the pure logic of the utility
helpers for the sonnet game. This included the
utility functions such as capWordsToLength (which is used to structure
the string to choose the next word coming up in the sequence)
and wordToUnderScore() to hide the next word coming up. 
