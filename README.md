# Java Treasure Quest

A top-down 2D treasure hunt built with Java Swing. Explore a tile-based world, collect keys to unlock doors, and find the treasure chest. Speed boots help you cross the map faster.

![Gameplay screenshot showing the player, tile map, and key counter](docs/gameplay.png)

## Run on your computer

Install a **JDK 21** and open a terminal in the repository folder. No game engine or external Java libraries are needed.

**Windows (PowerShell)**

```powershell
.\build.ps1
java -jar build/java-treasure-quest.jar
```

If your school or work computer blocks PowerShell scripts, run the same build commands directly:

```powershell
New-Item -ItemType Directory -Force 'build/classes' | Out-Null
$javaFiles = (Get-ChildItem -Path src -Recurse -Filter *.java -File).FullName
javac -encoding UTF-8 -d build/classes $javaFiles
jar --create --file build/java-treasure-quest.jar --main-class main.Main -C build/classes . -C res .
java -jar build/java-treasure-quest.jar
```

**macOS or Linux**

```sh
sh build.sh
java -jar build/java-treasure-quest.jar
```

The JAR includes the maps, sprites, and tiles. An original 8-bit-style score and all four effects are synthesized in Java, so there are no audio downloads or external sound files. To run from an IDE instead, mark `src` as a source folder and `res` as a resource folder, then run `main.Main`.

## Controls

| Key | Move |
| --- | --- |
| W | Up |
| A | Left |
| S | Down |
| D | Right |

Walk into a key or boots to pick them up. Each locked door costs one key. Reach the chest to win.

## Project layout

- `src/main/`: window, game loop, input, collisions, audio, and HUD. Edit the notes in `RetroScore.java` to change the soundtrack and effects.
- `src/entity/` and `src/object/`: player movement and interactive objects
- `src/tiles/` and `res/`: tile rendering, map data, images, and audio

This is a work in progress. The `main` branch contains the treasure-hunt prototype; `game-con` is a separate development branch.

## Credits

Much of this game was inspired by and built with guidance from **RyiSnow**’s [**How to Make a 2D Game in Java**](https://www.youtube.com/playlist?list=PL_QPQmz5C6WUF-pOQDsbsKbaBZqXj4qSq) tutorial series.
