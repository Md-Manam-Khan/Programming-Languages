# C Programming

A structured collection of **216 standalone C exercises**, numbered from `000` to `215`. The examples begin with basic input/output and gradually introduce the core building blocks of procedural programming, then move into pointers, structures, file handling, and dynamic memory allocation.

![C](https://img.shields.io/badge/C-00599C?style=flat&logo=c&logoColor=white)
![Exercises](https://img.shields.io/badge/exercises-216-blue)
![Status](https://img.shields.io/badge/status-ongoing-yellow)

## What this folder covers

- Basic syntax, variables, input, and output
- Operators and expressions
- Conditions and decision-making
- Loops and pattern printing
- Number and digit manipulation
- Arrays, searching, and sorting
- Matrices and two-dimensional arrays
- Strings and character handling
- Functions and parameter passing
- Recursion
- Pointers and pointer arithmetic
- Structures
- File handling
- Dynamic memory allocation

## File order

Every source file starts with a three-digit prefix:

```text
000_...
001_...
002_...
```

The number represents the **suggested learning order**, not a difficulty rating. Start at `000` and move forward if you are using this folder as a beginner's progression. You can also jump to a specific topic when revising.

## Topic map

| File range | Main topics |
|---|---|
| `000`–`005` | First programs, input/output, variables, operators, and swapping values |
| `006`–`007` | Basic mathematical applications: acceleration and temperature conversion |
| `008`–`029` | Conditions, loops, and pattern printing |
| `030`–`037` | Number and digit problems, prime numbers, GCD, LCM, and Armstrong numbers |
| `038`–`045` | Additional loop-based exercises and number sequences |
| `046`–`066` | Arrays, searching, sorting, and array manipulation |
| `067`–`079` | Matrices and two-dimensional arrays |
| `080`–`101` | Strings and character handling |
| `102`–`122` | Function fundamentals, parameters, and return values |
| `123`–`142` | Functions applied to arrays, matrices, strings, and menu-driven programs |
| `143`–`160` | Recursion, including numeric, array, and string examples |
| `161`–`177` | Pointers, pointer arithmetic, and pointer-based array/string operations |
| `178`–`189` | Structures and working with structured records |
| `190`–`203` | File creation, reading, writing, searching, and record operations |
| `204`–`215` | Dynamic memory allocation with `malloc`, `calloc`, `realloc`, and `free` |

## Requirements and compilation

You need a C compiler such as GCC or Clang.

**Note about the file extension:** the source files currently use an uppercase `.C` extension. GCC and some other compiler toolchains may interpret `.C` as C++, so the commands below explicitly tell the compiler to treat the input as C.

On Linux or macOS:

```bash
gcc -x c "000_HelloWorld.C" -o program
./program
```

On Windows (with GCC installed):

```powershell
gcc -x c "000_HelloWorld.C" -o program.exe
.\program.exe
```

Compile and run one exercise at a time. The filenames may contain different topic names, so replace `000_HelloWorld.C` with the file you want to run.

If the files are renamed from `.C` to `.c`, the explicit `-x c` option is no longer necessary:

```bash
gcc "000_HelloWorld.c" -o program
```

## How to use the exercises

1. Read the source and identify the concept being demonstrated.
2. Predict the output before compiling the program.
3. Run it with the original input.
4. Modify the values, conditions, or loop boundaries and observe the result.
5. Test edge cases, including zero, negative values, single-element arrays, and boundary indices where relevant.
6. Recreate the solution yourself after you understand it.

## Learning note

When a later program feels confusing, revisit the earlier examples that introduce its prerequisites. C makes details such as memory, array boundaries, and pointer behaviour visible, so take time to understand what each operation actually does.

---

[Back to the repository overview](../README.md)
