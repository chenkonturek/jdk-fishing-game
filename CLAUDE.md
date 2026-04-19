# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run

```bash
make run        # compile + run
make compile    # compile only (outputs to out/)
make clean      # remove out/
```

Without make:
```bash
mkdir out && javac -d out src/*.java && java -cp out FishingGame
```

Requires JDK 21 (`brew install openjdk@21`; add `/opt/homebrew/opt/openjdk@21/bin` to PATH).

No build framework — plain `javac` + `java`, no packages.

## Architecture

Six classes, no packages, all in `src/`:

- **`FishingGame.java`** — `main()`: player name prompts, welcome splash, top-level game loop calling `GameEngine` and `Display`.
- **`GameEngine.java`** — Owns `Pool` and `Player[]`. `executeDraw()` returns a `TurnResult` record; `advanceTurn()` increments player index and round (round increments only when index wraps 1→0, i.e. after both players go).
- **`Pool.java`** — `ArrayList<Item>` shuffled at construction; `draw()` removes last element (O(1)). 42 total items: 24×£1 Tiddler, 10×£5 Bass, 5×£10 Perch, 1×£100 Carp, 2×Stinky Sock.
- **`Item.java`** — `enum ItemType` backed value object with `value`, `displayName`, `symbol`. Static factory `Item.of(ItemType)`.
- **`Player.java`** — Holds name, running score, and caught-item history.
- **`Display.java`** — All static methods, pure rendering. Uses ANSI escape `\033[H\033[2J` for clear-screen, `Thread.sleep(400ms)` for cast animation.

## Game Rules

- 2 players alternate turns drawing from the shared pool over 10 rounds (20 draws total).
- Drawing a Stinky Sock ends the game immediately — that player loses.
- Otherwise, highest cumulative fish value after all 20 turns wins; `getWinner()` returns `null` on tie.

## Verification Checklist (from specs)

1. `make compile` — zero errors, `out/*.class` created.
2. `make run` — welcome screen, prompts for 2 names.
3. Turn alternation, score accumulation, round counter reaches 10.
4. Sock edge case: temporarily populate pool with only socks → immediate termination + correct loss message.
5. Full game edge case: 20 turns, no sock → winner/tie announcement.