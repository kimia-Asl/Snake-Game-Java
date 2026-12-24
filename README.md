<img width="1005" height="1247" alt="snake-game" src="https://github.com/user-attachments/assets/2e7b67c6-d16c-4e28-bd19-5c058687a39a" />
# Snake-Game-Java

A refactored, Java 11-compatible terminal-based **Snake Game** built with clean object-oriented design and organized under the `snake` package.

## Features

- **Clean Package Architecture**: Modular classes (`Main`, `GamePanel`, `Snake`, `Food`, `Point`) under `src/snake/`.
- **Java 11 Compatible**: Uses standard Java 11 syntax without preview/newer-JDK-only constructs.
- **Direction & Collision Logic**: Prevents direct 180-degree reversals (`U`/`D`, `L`/`R`) and detects wall and self-collisions.
- **Safe Food Spawning**: Chooses food coordinates only from unoccupied grid cells using `ThreadLocalRandom`.
- **Proper Value Semantics**: `Point` overrides `equals`, `hashCode`, and `toString` for reliable `List.contains` and collision checks.

## Project Structure

```text
Snake-Game-Java/
├── .gitignore
├── README.md
└── src/
    └── snake/
        ├── Food.java
        ├── GamePanel.java
        ├── Main.java
        ├── Point.java
        └── Snake.java
