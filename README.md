# JDK Fishing Game

A two-player CLI fishing game written in plain Java. Players take turns casting into a shared pool of fish — but watch out for the Stinky Sock.

## Game Rules

- 2 players alternate drawing from a pool of 42 items over 10 rounds (20 draws total)
- Drawing a **Stinky Sock** applies a -£3 penalty to that player's score — the game continues
- Otherwise, the player with the highest cumulative fish value wins
- Ties are possible

### Pool Contents

| Item        | Count | Value |
|-------------|-------|-------|
| Tiddler     | 24    | £1    |
| Bass        | 10    | £5    |
| Perch       | 5     | £10   |
| Carp        | 1     | £100  |
| Stinky Sock | 2     | -£3   |

## Requirements

- JDK 21
- `make` (optional — see below)

### Install JDK 21 (macOS)

```bash
brew install openjdk@21
```

Add to your shell profile (`~/.zshrc` or `~/.bash_profile`):

```bash
export PATH="/opt/homebrew/opt/openjdk@21/bin:$PATH"
```

## Installation & Running

```bash
# Clone or download the repo, then:
make run
```

This compiles all sources into `out/` and launches the game. On first run it will prompt for both players' names.

### Without make

```bash
mkdir -p out
javac -d out src/*.java
java -cp out FishingGame
```

### Other make targets

```bash
make compile   # compile only (outputs to out/)
make clean     # remove out/
```

## Project Structure

```
jdk-fishing-game/
├── src/
│   ├── FishingGame.java   # entry point, game loop
│   ├── GameEngine.java    # turn management, win/loss logic
│   ├── Pool.java          # shuffled item pool
│   ├── Item.java          # item types and values
│   ├── Player.java        # player state and score
│   └── Display.java       # all console rendering and animations
├── Makefile
└── out/                   # compiled .class files (created at build time)
```
