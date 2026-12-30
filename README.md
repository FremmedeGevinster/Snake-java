# Snake

The classic Snake game, written in plain Java with a Swing interface. No external libraries.

| Start of a game | Later in a game |
| --- | --- |
| ![Snake at the start of a game](screenshots/start.png) | ![A longer snake late in a game](screenshots/end.png) |

I first built this about three years ago while learning Java. I came back to it in December 2026 to tidy up the code, refresh the design and add a few missing features.

The original game was written without AI. In the 2026 update, I used AI for the visual design and for help with debugging for the new functions.

## Run it

You need Git and a Java Development Kit (JDK).

```bash
git clone https://github.com/FremmedeGevinster/Snake-java.git
cd Snake-java
javac *.java
java Main
```

## How to play

Press **Start**, then steer the snake to the apples to grow. The game ends if you hit a wall or yourself.

| Control | Action |
| --- | --- |
| `W` / `↑` | Up |
| `A` / `←` | Left |
| `S` / `↓` | Down |
| `D` / `→` | Right |
| **Start** | Starts the game |
| **Restart** | Starts a new game, even in the middle of one |
| **Exit** | Closes the game |

Your current length is shown at the top.

## Change the gameplay

The gameplay settings are in `Model.java`:

| Setting | What to change |
| --- | --- |
| Speed | `speedMS`, the time between moves in milliseconds. A lower number makes the snake faster, default 200 (ms) |
| Apples generated | `numApples`, How many apples are on the board at once. The default is 5. |
| Board Size | `SIZE`, How big the board is. The default is 12 -> 12x12 tiles. |
| Tile Size |`TILE_SIZE`, How big each tile is (pixels). Default is 42 pixels. Needs changing for a big board size to minimize the size of the window.
| Starting length | `startLength`, The number of snake tiles placed when a game begins, default 2 |
| Starting direction | `'U'`, `'D'`, `'L'` or `'R'` for up, down, left or right |

Compile and run the game again after changing anything.

## How the code is organized

The game logic, the interface and the game loop are kept in separate classes:

| File | Responsibility |
| --- | --- |
| `Main.java` | Starts the program |
| `Control.java` | Runs the game loop and connects the model to the interface |
| `Model.java` | Game state, rules and settings: movement, apples and resetting |
| `GUI.java` | The window, the 12×12 board, the buttons and collision checks |
| `KeyboardInputs.java` | Turns key presses into directions |

## What I worked on in the cleanup

- **Design:** a cleaner board, a simpler top bar and a solid green snake
- **Controls:** arrow keys, and WASD that works with or without Caps Lock
- **Restart:** a new game without closing the window
- **Game loop:** now runs until the game is closed, not just until it is lost. This keeps the game responsive and makes it possible to restart without reopening the application.
- **Changeable map size:** Can now change map size without game breaking: things generating in the wrong or not all tiles.
