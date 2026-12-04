# Java Minesweeper

A small Minesweeper game written in Java, with both a Swing graphical interface and a text-based version.

## Requirements

- Java 25 or later
- Maven

## Build and run

```sh
mvn package
java -cp target/classes demineur.DémineurSwing
```

In the graphical game, left-click a cell to reveal it and right-click to place or remove a flag.

To run the text-based version instead, use `demineur.DémineurTxt` as the main class.
