# Assignment 2. Playlist

## 1. What the program does
This program is the core of a small music app. An `Artist` never changes after it is created. A `Song` belongs to one artist and counts its plays and likes. A `Playlist` keeps songs in a fixed order in an array, and the same song can be in several playlists at once. Bad input never crashes the program: missing or impossible values are stored as unknown ("Unknown artist", "Untitled" or 0).

![Class diagram](docs/classes.png)

## 2. How to compile and run
Java 17 or newer is required. From the project folder:

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Main output:

![Main output](docs/screenshots/main.png)

All tests passing:

![Tests](docs/screenshots/test.png)

## 3. Questions

**Why may getArtist() return the object itself, while getSongs() must return a new array?**
An `Artist` cannot be changed after it is created, because all its fields are `final` and it has no setters. So it is safe to give the object to anyone. An array can be changed. If `getSongs()` returned the real `songs` array, other code could replace songs or put `null` inside, and the playlist would break. So `getSongs()` returns a new array with the same songs.

**Why is the link between Playlist and Song an aggregation?**
A song can live without a playlist, and it can be in several playlists at the same time. If a playlist is deleted or a song is removed from it, the `Song` object and its plays stay. In `Main`, the song "Sunrise" is in two playlists and shows the same number of plays in both.

**One bug I met and how I fixed it:**
In `add()` I wrote `songs[i] == name`. It was wrong because I must check if the same song `s` is already in the playlist, not the playlist name. I fixed it by writing `songs[i] == s`. I also had `index > 0` in `get()`, so the first song could not be taken. I fixed it with `index >= 0`.

## 4. AI use
Tool: Claude.
It helped with the Git setup and with explanations. It was used to understand tasks and eliminate errors. I read and tested the code. AI code completion in the IDE is turned off.