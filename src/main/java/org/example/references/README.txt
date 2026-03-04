# JavaCourseToolbox

A personal Java **Toolbox** project that collects small, focused examples and heavily commented reference classes.  
It is designed so I can quickly revisit topics (data types, operators, control flow, OOP, arrays, exceptions, files) without digging through a messy `main` method.

---

## How to run

1. Open the project in your IDE (e.g., IntelliJ).
2. Make sure all `.java` files are in the same package (for example, `toolbox`).
3. Run the `MainToolbox` class.
4. Use the menu in the console to choose which reference/demo to run.

---

## Project structure (main classes)

- `MainToolbox`  
  Console menu that lets me choose which reference chapter to run.

- `BasicsReference`  
  Covers all 8 primitive types, `String`, arithmetic/unary/assignment/relational/logical operators, ternary `?:`, bitwise operators, and operator precedence.

- `ControlFlowReference`  
  Shows `if`, `if-else`, `if-else-if`, `switch`, and all three loops (`while`, `do-while`, `for`), including `break` and `continue`.

- `OOPReference`  
  Explains classes and objects, fields, methods, constructors, the `this` keyword, basic encapsulation with getters/setters, and a simple inheritance example (`Animal` / `Dog`).

- `ArrayReference`  
  Demonstrates arrays (creation, indexing, `.length`), looping with `for` and enhanced `for-each`, and `ArrayList` basics (`add`, `get`, `set`, `remove`, `size`, `contains`, `clear`).

- `ExceptionReference`  
  Introduces exceptions, `try`/`catch`, multiple `catch` blocks, `finally`, and basic `throw` usage.

- `FileReference`  
  Simple text file I/O using `FileWriter`/`BufferedWriter` and `FileReader`/`BufferedReader` with try-with-resources.

---

## Goal

This project is both:

- A **learning log** of my progress in Java, and  
- A **toolbox** I can reuse later when I forget syntax or concepts and want small, clear examples to copy from.
