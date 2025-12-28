## What is JDK?
**JDK (Java Development Kit)** is required to develop Java applications.

It includes:
- Java compiler (`javac`)
- Java runtime tools
- Core libraries
- JRE

JDK is needed to write, compile, and run Java programs.

---

## What is JRE?
**JRE (Java Runtime Environment)** provides the environment required to run Java applications.

It includes:
- JVM
- Core Java libraries

From Java 11 onwards, JRE is no longer distributed separately, but its components
are included within the JDK.

---

## What is JVM?
**JVM (Java Virtual Machine)** is responsible for executing Java bytecode.

Main responsibilities:
- Loading class files
- Verifying bytecode
- Managing memory
- Executing instructions

JVM enables Java to be platform-independent.

---

## What is Bytecode?
Bytecode is the intermediate code generated after compiling Java source code.

Execution flow:
Java Source (.java)
↓
javac compiler
↓
Bytecode (.class)
↓
JVM


Bytecode is not tied to any specific operating system.

---

## What Does “Write Once, Run Anywhere” Mean?
Java programs are compiled into bytecode, not machine-specific code.
This bytecode can run on any system that has a JVM.

Because of this:
- The same `.class` file can run on Windows, Linux, or macOS
- No recompilation is needed for different platforms

This concept is called **Write Once, Run Anywhere (WORA)** and is one of Java’s
core strengths.
