# C++ Programming

This folder currently contains **10 standalone C++ examples**, with an emphasis on object-oriented programming (OOP). The programs demonstrate how classes, objects, constructors, access control, inheritance, and polymorphism can be used to organise code.

![C++](https://img.shields.io/badge/C%2B%2B-00599C?style=flat&logo=cplusplus&logoColor=white)
![Focus](https://img.shields.io/badge/focus-object--oriented%20programming-blue)
![Status](https://img.shields.io/badge/status-ongoing-yellow)

## What this folder covers

The current examples introduce concepts including:

- Classes and objects
- Data members and member functions
- `public` and `private` access control
- Constructors and object initialisation
- Arrays of objects
- Static class members
- Inheritance and class hierarchies
- Virtual functions and runtime polymorphism

The folder is currently focused on OOP practice. Additional C++ topics can be added as the collection grows.

## How the files are organised

Unlike the numbered C exercises and prefixed Java examples, the C++ files use descriptive filenames. There is no strict numeric sequence, and most examples can be studied independently.

For a first pass through the OOP examples, use this conceptual order:

1. Start with simple classes, objects, and member functions.
2. Study constructors and object initialisation.
3. Understand `public` and `private` access control.
4. Explore arrays of objects and static members.
5. Move on to inheritance and class hierarchies.
6. Finish with virtual functions and runtime polymorphism.

Choose the source file whose name matches the concept you want to practise. Some filenames contain spaces, so keep the quotation marks when compiling them from a terminal.

## Requirements and compilation

You need a C++ compiler, such as G++ or Clang++.

On Linux or macOS:

```bash
g++ "Circle constructor.cpp" -o program
./program
```

On Windows (with G++ installed):

```powershell
g++ "Circle constructor.cpp" -o program.exe
.\program.exe
```

Compile and run each source file separately. These are independent examples rather than a single multi-file application.

## How to practise

- Draw a simple diagram of each class: its data, methods, and access level.
- Try accessing a `private` member from outside the class and understand the compiler error.
- Change constructor arguments and observe how object state changes.
- Add another derived class to an inheritance example and examine what it inherits or overrides.
- Experiment with virtual and non-virtual functions to understand the difference in behaviour.

## Learning note

Avoid treating C++ as only C with different input/output syntax. OOP becomes useful when you understand how objects combine state and behaviour, how access is controlled, and how relationships between classes are represented.

---

[Back to the repository overview](../README.md)
