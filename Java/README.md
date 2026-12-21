# Java Programming

A growing collection of **93 standalone Java examples**, arranged to progress from core syntax into object-oriented programming, collections, generics, functional programming, concurrency, file handling, networking, databases, and modern Java language features.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Examples](https://img.shields.io/badge/examples-93-blue)
![Status](https://img.shields.io/badge/status-ongoing-yellow)

## What this folder covers

The current collection includes:

- Java syntax, variables, input/output, conditions, and loops
- Arrays, strings, methods, and method overloading
- Classes, objects, constructors, encapsulation, and static members
- Inheritance, overriding, polymorphism, abstract classes, and interfaces
- Nested classes, anonymous classes, and enums
- Exception handling and custom exceptions
- Collections, iterators, comparators, and generics
- Lambda expressions, functional interfaces, method references, and streams
- File I/O and serialization
- Threads, synchronization, and `ExecutorService`
- Common design patterns and callback-style interfaces
- Modern Java features, reflection, and annotations
- Regular expressions and date/time APIs
- Networking, HTTP clients, and JDBC
- The `Path`/`Files` API, NIO buffers, and channels

These are Java learning examples. The folder does not currently contain an Android application or a complete backend application.

## File order and naming

The files use a four-letter lowercase prefix that progresses alphabetically:

```text
aaaa_...
aaab_...
aaac_...
...
aado_...
```

The prefix indicates the **suggested learning order**. Start with `aaaa_FirstJavaCode.java` and move forward to build up the concepts progressively. The descriptive part of each filename identifies the topic.

Java also requires a public class name to match its source filename. Keep the filenames unchanged unless you update the corresponding public class name too.

## Topic map

| Prefix range | Main topics |
|---|---|
| `aaaa`–`aaam` | First program, variables, I/O, control flow, arrays, strings, methods, and command-line arguments |
| `aaan`–`aabg` | Classes, objects, constructors, encapsulation, inheritance, polymorphism, interfaces, nested classes, and enums |
| `aabh`–`aabl` | Exception handling, custom exceptions, and try-with-resources |
| `aabm`–`aabx` | Collections, iterators, comparators, and generics |
| `aaby`–`aacc` | Lambda expressions, functional interfaces, method references, and streams |
| `aacd`–`aack` | File reading/writing, serialization, threads, synchronisation, and executor services |
| `aacl`–`aado` | Callback patterns, design patterns, `Optional`, modern language features, reflection, annotations, regex, date/time, networking, JDBC, and NIO |

The prefix ranges are a navigation guide; read the individual filenames to see the specific concept covered by each example.

## Requirements and running the examples

Install a Java Development Kit (JDK). Compile and run an individual example from inside this folder:

```bash
javac aaaa_FirstJavaCode.java
java aaaa_FirstJavaCode
```

The class name passed to `java` does not include the `.java` extension.

**JDK version note:** some later examples use modern language features, including record patterns and pattern matching for `switch`. Use **JDK 21 or newer** to run the complete set of examples without needing preview-feature flags. Earlier examples may work with older JDK versions.

Some networking and JDBC examples may also need environment-specific setup, such as network access or a configured database and JDBC driver. Check the individual source file before running those examples.

## How to study the examples

1. Read the source file and identify the new language feature.
2. Trace the code and predict the output before running it.
3. Compile and run the file independently.
4. Change the example: add another object, input, collection element, or condition.
5. For OOP examples, identify what each class is responsible for and how objects interact.
6. For collections, streams, and concurrency, test small cases so the behaviour is easy to observe.

## Learning note

If you already know C or C++, some Java syntax will feel familiar. Focus on the differences in Java's object model, type system, standard library, and runtime rather than simply translating syntax from another language.

---

[Back to the repository overview](../README.md)
