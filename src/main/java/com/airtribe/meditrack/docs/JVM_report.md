# Java Virtual Machine (JVM) -- Summary Report

## 1. Introduction

The **Java Virtual Machine (JVM)** is the runtime environment that
executes Java bytecode. It acts as an intermediary between Java programs
and the operating system, enabling Java's platform independence. Java
source code is compiled into **bytecode (.class files)** which the JVM
interprets or compiles into machine code during execution.

------------------------------------------------------------------------

## 2. JVM Architecture Overview

The JVM consists of three main components:

1.  **Class Loader Subsystem**
2.  **Runtime Data Areas**
3.  **Execution Engine**

Execution flow:

Java Source Code (.java) → Java Compiler (javac) → Bytecode (.class) →
JVM → Machine Code

------------------------------------------------------------------------

## 3. Class Loader

The **Class Loader** loads compiled Java classes into memory only when
they are required.

### Main Class Loaders

-   **Bootstrap Class Loader** -- Loads core Java libraries.
-   **Extension Class Loader** -- Loads extensions and external
    libraries.
-   **Application Class Loader** -- Loads classes from the application
    classpath.

### Class Loading Process

1.  **Loading** -- Reads the .class file into memory.
2.  **Linking**
    -   Verification
    -   Preparation
    -   Resolution
3.  **Initialization** -- Assigns values to static variables and
    executes static blocks.

------------------------------------------------------------------------

## 4. Runtime Data Areas

### Method Area

Stores class metadata such as: - Method definitions - Runtime constant
pool - Static variables

### Heap

The **Heap** stores objects and arrays created during runtime. Example:

``` java
Student s = new Student();
```

Objects created using `new` are allocated in the heap. Memory is managed
using **Garbage Collection**.

### Java Stack

Each thread has its own **stack** which stores: - Local variables -
Method calls - Stack frames

Errors: - `StackOverflowError` -- Too much recursion -
`OutOfMemoryError` -- Insufficient stack memory

### Program Counter (PC) Register

Each thread has a **PC register** that keeps track of the current
instruction being executed.

------------------------------------------------------------------------

## 5. Execution Engine

The **Execution Engine** executes the bytecode using:

-   **Interpreter**
-   **JIT (Just-In-Time) Compiler**
-   **Garbage Collector**

### Interpreter

Reads bytecode instructions line by line and executes them.

Advantages: - Fast startup - Simple execution

Disadvantage: - Slower for large applications

------------------------------------------------------------------------

## 6. JIT Compiler vs Interpreter

  ------------------------------------------------------------------------
Feature          Interpreter                 JIT Compiler
  ---------------- --------------------------- ---------------------------
Execution        Line-by-line execution      Converts bytecode to native
code

Speed            Slower                      Faster

Optimization     Minimal                     High runtime optimization
------------------------------------------------------------------------

The **JIT compiler** improves performance by compiling frequently used
code (hotspots) into optimized machine code.

------------------------------------------------------------------------

## 7. Write Once, Run Anywhere (WORA)

Java's core philosophy is **Write Once, Run Anywhere**.

A Java program is compiled into platform‑independent **bytecode**. Any
system with a JVM can execute this bytecode without recompilation.

Example: A program compiled on Windows can run on Linux or macOS as long
as a compatible JVM exists.

Benefits: - Platform independence - Easier software distribution -
Reduced development cost

------------------------------------------------------------------------

## 8. Conclusion

The JVM provides a powerful runtime environment that manages class
loading, memory, and execution of Java programs. By combining
interpreters, JIT compilation, and automatic memory management, the JVM
ensures efficient and portable execution of Java applications across
different platforms.
