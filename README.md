# Assignment 2: Playlist

## 1. What the program does & Class Diagram
This Java application simulates the core of a music app using three classes: `Artist`, `Song`, and `Playlist`.
- **`Artist`** is an immutable class representing a musician with a name, genre, and debut year.
- **`Song`** belongs to an `Artist` and tracks its duration, play count, and likes (at most one like per play).
- **`Playlist`** stores unique `Song` objects in a fixed-size array in order, allowing songs to be added, removed without gaps, moved up, and played together. The same song object can be shared across multiple playlists at the same time.

![UML Class Diagram](docs/classes.png)

## 2. How to Compile, Run & Screenshots

Compile from the project root:
```bash
javac -d out src/*.java