# Plan: JDK Fishing Game

## Context
Build a two-player interactive CLI fishing game from scratch in a blank Java project directory. Players take turns drawing items from a shared pool; a stinky sock terminates the game immediately (that player loses), otherwise the player with the highest cumulative fish value after 10 rounds each wins.

---

## File Structure

```
jdk-fishing-game/
├── src/
│   ├── FishingGame.java    # Entry point: main(), player name prompts, top-level loop
│   ├── GameEngine.java     # Turn management, round counter, win/loss logic
│   ├── Pool.java           # Pool of items: shuffled ArrayList, draw(), counts
│   ├── Item.java           # Enum-backed value object (ItemType + value + displayName)
│   ├── Player.java         # Name, score, caught-item history
│   └── Display.java        # All console rendering: ASCII pool, animations, scores
├── Makefile                # compile / run / clean targets
└── out/                    # compiled .class files (created at build time)
```

No packages, no build framework — plain `javac` + `java`.

---

## Pool Design

42 total items, shuffled once at construction:

| Item           | Count | Value |
|----------------|-------|-------|
| £1 Tiddler     | 24    | £1    |
| £5 Bass        | 10    | £5    |
| £10 Perch      | 5     | £10   |
| £100 Carp      | 1     | £100  |
| Stinky Sock    | 2     | —     |

Draw = `list.remove(list.size() - 1)` (O(1), no re-shuffle needed).  
Sock probability starts at ~4.8%, rises to ~13% by turn 20 if neither drawn.

---

## Class Design

### `Item.java`
- `enum ItemType { FISH_1, FISH_5, FISH_10, FISH_100, STINKY_SOCK }`
- Fields: `ItemType type`, `int value`, `String displayName`, `char symbol`
- `static Item of(ItemType)` factory

### `Pool.java`
- `ArrayList<Item> items` initialised and shuffled in constructor
- `Item draw()` — removes last element
- `int remaining()`
- `Map<ItemType, Long> getCounts()` — for display

### `Player.java`
- `String name`, `int totalScore`, `List<Item> caughtItems`
- `void addItem(Item)`, `int getScore()`, `String getName()`

### `GameEngine.java`
- Fields: `Pool pool`, `Player[] players`, `int currentRound` (1–10), `int currentPlayerIndex`
- `record TurnResult(Player player, Item caught, boolean sockCaught)`
- `TurnResult executeDraw()` — draws item, updates player state
- `void advanceTurn()` — increments index; increments round when index wraps to 0
- `boolean isGameOver()` — round > MAX_ROUNDS
- `Player getWinner()` — highest score; null if tie

### `Display.java`
- All methods static, pure rendering
- `renderPool(Pool, Player[], int round)` — ASCII pond with item counts + scores sidebar
- `animateCast()` — 3-frame dot animation via `Thread.sleep(400ms)`
- `showCatch(Item)` — announces what was caught
- `showSockLoss(Player)` — dramatic sock reveal
- `showGameEnd(Player[], Player winner)` — final scoreboard
- `clearScreen()` — ANSI escape `\033[H\033[2J`

---

## Game Loop (in `FishingGame.main`)

```
show welcome splash
prompt player 1 and player 2 names
init GameEngine

while round <= 10:
    clearScreen()
    renderPool(pool, players, round)
    prompt current player to press ENTER
    TurnResult result = engine.executeDraw()
    animateCast()
    showCatch(result.caught())

    if result.sockCaught():
        showSockLoss(result.player())
        showGameEnd(players, null)   // loser = sock catcher
        exit

    engine.advanceTurn()   // round increments after both players go

showGameEnd(players, engine.getWinner())
```

Round counter rule: increments only when `playerIndex` wraps from 1 → 0 (i.e. after both players complete a turn).

---

## ASCII Display

**Pool view (refreshed each turn):**
```
  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
  ~  f  f    F   f  f     *   f  f  ~   ~
  ~    f    f  f   f   F    f    f   F  ~
  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
  Remaining: 38 items

  FISH COUNTS:          SCORES:
  £1   Tiddler  : 23    Player 1 (Alice): £0
  £5   Bass     : 10    Player 2 (Bob):   £0
  £10  Perch    :  5    Round: 1 / 10
  £100 Carp     :  1    Turn: Alice's
  -£3 Socks     :  2
```

**Sock reveal:**
```
  You reached in and pulled out...

       ,/|
      //||   S T I N K Y   S O C K
     // ||
  __|/  ||___

  [Player] loses! The sock has spoken.
```

**Final scoreboard:**
```
  ====== FINAL SCORES ======
  Alice :  £47  |  8 fish
  Bob   :  £23  |  7 fish
  ==========================
  WINNER: Alice with £47!
```

---

## Makefile

```makefile
SRC_DIR = src
OUT_DIR = out
SOURCES = $(wildcard $(SRC_DIR)/*.java)
MAIN    = FishingGame

all: compile

compile:
	mkdir -p $(OUT_DIR)
	javac -d $(OUT_DIR) $(SOURCES)

run: compile
	java -cp $(OUT_DIR) $(MAIN)

clean:
	rm -rf $(OUT_DIR)
```

---

## Build & Run

```bash
# Prerequisites (macOS)
brew install openjdk@21
export PATH="/opt/homebrew/opt/openjdk@21/bin:$PATH"

# Build and run
make run

# Or without make
mkdir out && javac -d out src/*.java && java -cp out FishingGame
```

---

## Verification

1. `make compile` — zero errors, `out/*.class` files created
2. `make run` — welcome screen, prompts for 2 player names
3. Play normally: verify turn alternation, score accumulation, round counter reaching 10
4. Edge case: force a stinky sock draw (temporarily init pool with only socks) — verify immediate termination and correct loss message
5. Edge case: play all 20 turns without a sock — verify winner announcement and tie handling
