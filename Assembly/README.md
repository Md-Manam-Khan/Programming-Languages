# 8086 Assembly Learning Collection

This folder contains standalone **8086 Assembly** examples written in **MASM/TASM-style syntax** for DOS. The programs use DOS `INT 21H` services and are intended for learning registers, memory, arithmetic, branching, loops, arrays, strings, and the stack.

> **Architecture matters:** these files are 16-bit 8086 DOS programs. They are not NASM x86-64 Linux programs and will not run directly in a modern Windows/Linux terminal.

## Requirements

- An 8086-compatible assembler such as MASM or TASM
- DOSBox (or another DOS environment) to run the resulting DOS executable

A typical MASM workflow inside DOS is:

```text
masm 03_Add_Two_Numbers.asm;
link 03_Add_Two_Numbers.obj;
03_Add_Two_Numbers.exe
```

The exact commands can differ by MASM/TASM version. If using TASM, the equivalent assemble/link commands are commonly:

```text
tasm 03_Add_Two_Numbers.asm
tlink 03_Add_Two_Numbers.obj
03_Add_Two_Numbers.exe
```

## Learning path

Read and run the files in roughly this order:

1. **Output and input:** `01_Hello_World`, `02_Read_And_Echo_Character`
2. **Arithmetic:** `03_Add_Two_Numbers` through `06_Divide_Two_Numbers`
3. **Conditions:** `07_Even_Or_Odd` through `09_Largest_Of_Three`
4. **Loops and arrays:** `10_Sum_From_1_To_N`, `11_Factorial`, `12_Array_Sum` through `14_Linear_Search`
5. **Strings and stack:** `15_Reverse_Array` through `19_Count_Even_And_Odd_Array_Values`
6. **Bitwise and stack fundamentals:** `20_Bitwise_Operations`, `21_Stack_Push_And_Pop`

## Important concepts

| Concept | Instructions / features to notice |
|---|---|
| Copy data | `MOV`, `LEA` |
| Arithmetic | `ADD`, `ADC`, `SUB`, `MUL`, `DIV`, `INC`, `DEC` |
| Compare and branch | `CMP`, `JE`, `JNE`, `JL`, `JAE` |
| Loops | `CX`, `LOOP`, conditional jumps |
| Arrays and strings | `SI`, `DI`, indexed memory operands |
| Stack | `PUSH`, `POP`, `CALL`, `RET` |
| Bitwise operations | `AND`, `OR`, `XOR`, `NOT`, `TEST` |
| DOS services | `INT 21H`, functions `01H`, `02H`, `09H`, `4CH` |

## Notes and limitations

- Each `.asm` file is a **standalone program**. Assemble and run one at a time.
- Most examples use fixed values in the data segment so beginners can focus on assembly instructions before adding keyboard input.
- `PRINT_NUM` is a small procedure included in the arithmetic examples that need to display a multi-digit unsigned decimal value.
- The factorial example is safe for `N <= 8` with a 16-bit result. Larger values overflow.
- The array-reversal example displays single-digit values to keep the output routine short.
- The string examples use fixed-length or zero-terminated strings as described in their comments.
- The bitwise example stores results in memory for inspection in a debugger; it does not print them.
- These are teaching examples, not production-grade input-validation routines.

## How to learn from each program

1. Read the comments and identify the input data.
2. Write down the initial values of the registers used.
3. Trace each instruction and update your register/memory table.
4. Predict the output before running the program.
5. Change the input values and test boundary cases.
6. Try rewriting the program without looking at the original.

## Contributing

If you add a program, include:
- A descriptive filename
- A short header comment explaining what it teaches
- Comments for non-obvious register usage
- The target architecture and assembler syntax
- Any input assumptions or overflow limitations

---

Part of the [Programming-Languages](../README.md) repository.
