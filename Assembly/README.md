# 8086 Assembly

A collection of **21 standalone 8086 Assembly programs** written in MASM/TASM-style syntax for DOS. These examples are intended to make low-level programming concepts easier to explore by working directly with registers, memory, instructions, and DOS services.

> **Target environment:** These are 16-bit 8086 DOS programs. They are not NASM x86-64 Linux programs and will not run directly in a modern Windows or Linux terminal.

## What this folder covers

- Basic program structure and DOS input/output
- Register-to-register data movement
- Integer arithmetic and comparisons
- Conditional jumps and loops
- Arrays and linear searching
- String length, reversal, and palindrome checks
- Bitwise operations
- Stack operations and procedures

## Learning order

The filenames are numbered in the suggested order. Work through them from `01` to `21`:

| Files | Concepts |
|---|---|
| `01`–`02` | Hello World; reading and echoing a character |
| `03`–`06` | Addition, subtraction, multiplication, and division |
| `07`–`09` | Even/odd, sign checking, and finding the largest of three values |
| `10`–`11` | Summation and factorial using loops |
| `12`–`15` | Array sum, maximum, linear search, and reversal |
| `16`–`19` | String length, reversal, palindrome checking, and counting even/odd array values |
| `20`–`21` | Bitwise operations and stack push/pop |

## Requirements

You will need:

- An 8086-compatible assembler, such as MASM or TASM
- A DOS environment or emulator, such as DOSBox, in which to run the assembled program

A typical MASM workflow from a DOS environment is:

```text
masm 03_Add_Two_Numbers.asm;
link 03_Add_Two_Numbers.obj;
03_Add_Two_Numbers.exe
```

A common TASM workflow is:

```text
tasm 03_Add_Two_Numbers.asm
tlink 03_Add_Two_Numbers.obj
03_Add_Two_Numbers.exe
```

The exact commands and prompts may vary by assembler version and DOS setup.

## Instructions and concepts to notice

| Concept | Instructions or features |
|---|---|
| Data movement | `MOV`, `LEA` |
| Arithmetic | `ADD`, `ADC`, `SUB`, `MUL`, `DIV`, `INC`, `DEC` |
| Comparisons and branching | `CMP`, `JE`, `JNE`, `JL`, `JAE` |
| Loops | `CX`, `LOOP`, conditional jumps |
| Arrays and strings | `SI`, `DI`, indexed memory operands |
| Procedures and stack | `CALL`, `RET`, `PUSH`, `POP` |
| Bitwise logic | `AND`, `OR`, `XOR`, `NOT`, `TEST` |
| DOS services | `INT 21H`, including functions `01H`, `02H`, `09H`, and `4CH` |

## Notes

- Each `.asm` file is a **separate program**. Assemble and run one file at a time.
- Many examples use fixed values declared in the data segment so the focus stays on the instructions being introduced. The input/output example reads a keyboard character.
- Several arithmetic examples use a small `PRINT_NUM` procedure to display an unsigned multi-digit decimal value.
- The factorial example is intended for values where the result fits in a 16-bit value; larger results will overflow.
- The array-reversal example keeps its output simple by displaying single-digit values.
- The bitwise example stores results for inspection rather than printing every result.
- These are teaching examples, not production-grade programs with comprehensive input validation.

## How to study each program

1. Read the comments and identify the data and initial register values.
2. Predict what each instruction will change.
3. Trace the important registers and memory locations on paper.
4. Predict the output before running the program.
5. Change the input values and test boundary cases.
6. Try rebuilding the program without looking at the original.

---

[Back to the repository overview](../README.md)
