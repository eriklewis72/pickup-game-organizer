# pickup-game-organizer
A Java terminal program that helps an organizer set up a pickup soccer game, track who's coming, and split confirmed players into balanced teams. 

## The Problem
Whenever my friends and I organize pickup soccer it is hard to keep track of who is coming and then once people have arrived to make balanced teams. This normally wastes a lot of time and people who are trying to play for only a short amount of time waste their time making teams or playing on teams that are clearly unfair. 

## How It Works
This program lets the organizer create one soccer game with a date, location, and player limit. They can then add players with a skill level, change each player's RSVP status, view confirmed roster, and also split confirmed players into two teams with similar total skill. The game is saved to a file when the program exits and then is loaded back the next time the program is started. 

![Flowchart](docs/flowchart.png)

## Tech Stack
- **Language:** Java
- **Libraries and tools:** Java's standard library only (Scanner, ArrayList, and java.io). Git and GitHub for version control.
- **Data storage:** The game is saved to a plain text file, game-data.txt, in the folder the program is run from.
- **External data sources:** None.
- **Interface:** Terminal

## Setup and Run
Requirements: Java JDK 17 or newer, and Git. Check that Java is installed with:
```
javac -version
```

**1. Clone the repo**
```
git clone https://github.com/eriklewis72/pickup-game-organizer.git
cd pickup-game-organizer
```

**2. Compile**
```
javac -d out src/*.java
```

**3. Run**
```
java -cp out Main
```

### Example

Input: create a game on 12/05 at Memorial Park with a limit of 4, add Alex (skill 5), Sam (4), Jordan (3), and Taylor (2), confirm all four, then view the roster and make teams.

Output:
```
Game: 12/05 at Memorial Park
Confirmed (4/4):
  - Alex (skill 5)
  - Sam (skill 4)
  - Jordan (skill 3)
  - Taylor (skill 2)
Not confirmed:
Open spots: 0

Team A (total skill 7):
  - Alex (skill 5)
  - Taylor (skill 2)

Team B (total skill 7):
  - Sam (skill 4)
  - Jordan (skill 3)
```

Choosing 6 (Exit) saves the game. Running `java -cp out Main` again prints `Loaded saved game: 12/05 at Memorial Park`.
## Roadmap

- [x] Create a soccer game with a date, location, and player limit
- [x] Add players and track confirmed vs. not confirmed
- [x] Show the confirmed roster and open spots
- [x] Handle invalid input without crashing
- [x] Save and reload the game from a file
- [x] Make balanced teams based on skill level
- [ ] Balance teams by position as well as skill
- [ ] Support sports other than soccer (the 2-22 player limit is soccer-specific)
- [ ] Desktop app with Swing instead of the terminal
- [ ] Save more than one game at a time

## Demo
Link: https://youtu.be/OhmIh53qxko 
