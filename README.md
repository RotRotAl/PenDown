# PenDown

**A tiny drawing language with a terminal-sized canvas and absolutely no
pretensions.**

PenDown reads a plain-text program, draws it one instruction at a time on a
10 x 10 board, and lets you watch the masterpiece (or respectable rectangle)
appear in your terminal.

## How it works

A PenDown program is a list of commands. Run the Java application, enter the
path to a `.txt` file when prompted, and keep EOF at the end of the program.
Drawing starts at position `(0, 0)`.

```text
setcolor red
pendown
forward 5
right 4
backward 5
left 4
EOF
```

PenDown commands are case-insensitive, so `EOF`, `eof`, and even `EoF` are
equally welcome. The code is not.

Movement stops at the edge of the board; the pen stays on the last in-bounds
position.

## Architecture

PenDown separates source processing from execution in a small compiler-style
pipeline:

```text
Source (.txt) -> Scanner (Tokenizer) -> Parser (Reflection Factory) -> VirtualMachine (Execution Engine)
```

The `Scanner` validates characters and converts nonblank source lines into
tokens. The `Parser` validates command operands and syntax, then creates
instruction objects dynamically with Java Reflection (`Class.forName`). Each
command follows the `Instruction` hierarchy: `Instruction` defines execution,
`UnaryInstruction` holds one operand, and `BinaryInstruction` holds two. This
avoids a monolithic command `switch-case`: adding an instruction class that
follows the hierarchy makes it available to the parser without modifying the
parser itself (the Open/Closed Principle).

The `VirtualMachine` executes the parsed instructions using an
`instructionIndex` instruction pointer. A `loop` instruction and its matching
`break` track remaining iterations, while nesting-depth tracking associates
each `break` with the correct loop scope. The parser rejects unmatched and
orphaned loop markers before execution.

## Command reference

| Command | Syntax | Description |
| --- | --- | --- |
| `forward` | `forward <steps>` | Move downward and draw when the pen is down |
| `backward` | `backward <steps>` | Move upward and draw when the pen is down |
| `right` | `right <steps>` | Move right and draw when the pen is down |
| `left` | `left <steps>` | Move left and draw when the pen is down |
| `jump` | `jump <x> <y>` | Move the pen to a position without changing direction |
| `pendown` | `pendown` | Lower the pen |
| `penup` | `penup` | Lift the pen so movement leaves no trail |
| `setcolor` | `setcolor <color>` | Change the pen color |
| `loop` | `loop <count>` | Repeat a loop block |
| `break` | `break` | Mark the end of a loop |
| `EOF` | `EOF` | End the program |

## Colors

Available color names include:

```text
white  black  red  green  yellow  blue  magenta  cyan
```

For example:

```text
setcolor cyan
```

## Loop syntax

Use `loop` with a number of repetitions, followed by `break` to end the block:

```text
loop 3
forward 2
right 2
break
EOF
```

## Running the project

PenDown uses a plain `src/` layout and requires only a JDK. From the repository
root, compile and run it with:

```sh
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out Main
```

When prompted, enter the full path to your PenDown program. In IntelliJ IDEA:

1. Open the repository as a project.
2. Make sure the project SDK is Java.
3. Run `src/Main.java`.
4. When prompted, enter the full path to your PenDown program.

Example prompt:

```text
Enter the path
/home/user/drawings/square.txt
```

The dependency-free test suite can also be compiled and run from the repository
root:

```sh
javac -d out $(find src test -name "*.java")
java -ea -cp out PenDownTest
```

## Writing a program

Every line contains exactly one instruction. Separate the instruction and its
operands with whitespace; extra surrounding or separating whitespace is ignored.

```text
operator                # operand-less instruction
operator operand        # unary instruction
operator operand operand # binary instruction
EOF
```

Invalid commands, incorrect operand counts, non-letter or non-digit characters,
and missing files will be reported in the terminal.
