# Assignment 2: Playlist

## 1. What the program does & Class Diagram
This Java application simulates the core of a music app using three classes: `Artist`, `Song`, and `Playlist`.
- **`Artist`** is an immutable class representing a musician with a name, genre, and debut year.
- **`Song`** belongs to an `Artist` and tracks its duration, play count, and likes (at most one like per play).
- **`Playlist`** stores unique `Song` objects in a fixed-size array in order, allowing songs to be added, removed without gaps, moved up, and played together. The same song object can be shared across multiple playlists at the same time.

![UML Class Diagram](docs/classes.png)

## 2. How to Compile, Run & Screenshots
Compile from the project root: `javac -d out src/*.java`
Run the demonstration: `java -cp out Main`
Run the tests: `java -cp out LabTests`

### Main output
![Main output](docs/screenshots/main.png)

### LabTests output
![LabTests output](docs/screenshots/LabTests.png)
## 3. Reflection Questions

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**
`Artist` is immutable: all its fields are `private final` and it has no setters, so returning the `Artist` reference directly cannot allow outside code to change its state. In contrast, `songs` is a mutable array inside `Playlist`. If `getSongs()` returned the original array, outside code could overwrite elements (for example, `songs[0] = null`) and break the playlist's internal state. Returning a new array copy protects the playlist.

**Why is the link between `Playlist` and `Song` an aggregation?**
It is an aggregation because a `Song` exists independently of any `Playlist`. If a song is removed from a playlist—or even if the playlist itself is destroyed—the `Song` object still exists and can belong to other playlists at the same time.

**One bug I met and how I fixed it:**
At first, when creating the `assignment2-playlist` folder inside an existing project, IntelliJ IDEA showed a warning that the Java files were outside the module source root and could not be compiled. I fixed this by opening `assignment2-playlist` as a separate standalone project with its own `src/` folder, `.gitignore`, and `README.md`.

## 4. AI Use
I used AI (Gemini) to help explain Java concepts, draft the PlantUML diagram.