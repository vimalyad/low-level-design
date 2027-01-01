# Low-level design in Java

Explore ten SOLID refactoring exercises, five design pattern examples and five larger design problems. Each directory is a standalone Java project. Some exercises share class names, so compile them separately.

## Start with a working example

Use JDK 21 or newer. From the repository root, run the parking lot simulation in a Bash shell.

```bash
cd problems/multi-level-parking-lot-system
mkdir -p out
javac --release 21 -d out $(find src -name '*.java')
java -cp out MultiLevelParkingLotSystem.src.Main
```

The example selects a compatible slot based on the entry gate. Compare the slot assignment strategy with the pricing rules in [SOLID exercise 4](SOLID/Ex4/).

## Refactoring and patterns

The [SOLID exercises](SOLID/) include the original prompts. They describe the starting code, so compare each prompt with the current implementation.

| Example | Question to explore |
| --- | --- |
| [Payment adapters](adapter-payments/) | How can clients use different payment providers through one interface? |
| [Map markers](flyweight-markers/) | Which style data can thousands of markers share? |
| [Immutable tickets](immutable-tickets/) | How can a ticket keep its state stable after construction? |
| [Report proxy](proxy-reports/) | Where should access checks and lazy loading happen? |
| [Metrics registry](singleton-metrics/) | Do concurrent callers and deserialization return the same instance? |

Run the registry app from `singleton-metrics/` so it can read `metrics.properties`. The standalone `ReflectionAttack` check deliberately attempts a second construction. The expected result is an exception with the message `Metrics Registry already initialized`.

## Design problems

| Project | Focus | Main class |
| --- | --- | --- |
| [Pen](problems/pen/) | Composition and writing behavior | `Pen.src.Main` |
| [Snake and ladder](problems/snake-and-ladder-game/) | Board setup and turns | `SnakeAndLadderGame.src.Main` |
| [Parking lot](problems/multi-level-parking-lot-system/) | Slot selection and pricing | `MultiLevelParkingLotSystem.src.Main` |
| [Movie tickets](problems/movie-ticket-booking-system/) | Seat locking and booking events | `Main` |
| [Elevator system](problems/elevator-system/) | Concurrent dispatch and emergency stops | `ElevatorSystem.Main` |

Use the same compilation steps in each project directory and substitute its main class. Snake and ladder prompts for the board dimension, player count and difficulty.

## Attribution

The refactoring exercises include material from Scaler School of Technology. See the [MIT license](LICENSE).
