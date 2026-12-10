# RAMlang

A simple interpreter of RAM machine code.

## Getting started

You'll need the JDK 21 to build the app. You can build and run the app using the following command:

```sh
./gradlew -q run --args="path/to/file.rl"
```

## Syntax

The alphabet is $\lbrace 0, 1 \rbrace$.

It is assumed that there is no limit of registers you can work with in a RAM machine. It is worth noting that the number
of the registers is known at the *compile time* (the number of registers cannot be a variable).

Labels and registers should be named in capital letters, numbers and underscores. Names cannot start with any number.

There are only 5 basic instructions, listed below with examples.

### Appending a symbol to the end of a register

```
[label] add <symbol> <register>
```

Example:

```
# R = "011"
add 0 R
# R = "0110"
```

### Deleting a symbol from the begging of a register

```
[label] del <register>
```

Example:

```
# R = "10"
del R
# R = "1"
del R
# R = ""
del R
# R = ""
```

### Conditional jump

```
[label] jmp <symbol> <register> <label>
```

Example:

```
# R = "10"
jmp 1 R E
add 0 R
E del R
# R = "0"
```

### Unconditional jump

```
[label] jmp <label>
```

Example:

```
# R = ""
add 1 R
jmp E
add 0 R
E add 1 R
# R = "11"
```

### Finishing the program execution

```
[label] continue
```