; 07_Even_Or_Odd
; Test the least significant bit with AND.
; Target: 8086, MASM/TASM syntax, DOS .EXE program.

DATA SEGMENT
    NUMBER DB 14
    EVEN_MSG DB 'Even number$'
    ODD_MSG DB 'Odd number$'
DATA ENDS

CODE SEGMENT
ASSUME CS:CODE, DS:DATA

START:
    MOV AX, DATA
    MOV DS, AX

    MOV AL, NUMBER
    AND AL, 1
    CMP AL, 0
    JE IS_EVEN

    LEA DX, ODD_MSG
    JMP DISPLAY_RESULT

IS_EVEN:
    LEA DX, EVEN_MSG

DISPLAY_RESULT:
    MOV AH, 09H
    INT 21H

    MOV AH, 4CH
    INT 21H


; Prints the unsigned 16-bit number stored in AX.
; Uses DOS interrupt 21h, function 02h.
PRINT_NUM PROC NEAR
    PUSH AX
    PUSH BX
    PUSH CX
    PUSH DX

    CMP AX, 0
    JNE PN_CONVERT
    MOV DL, '0'
    MOV AH, 02H
    INT 21H
    JMP PN_DONE

PN_CONVERT:
    MOV BX, 10
    XOR CX, CX

PN_DIVIDE:
    XOR DX, DX
    DIV BX
    PUSH DX
    INC CX
    CMP AX, 0
    JNE PN_DIVIDE

PN_OUTPUT:
    POP DX
    ADD DL, '0'
    MOV AH, 02H
    INT 21H
    LOOP PN_OUTPUT

PN_DONE:
    POP DX
    POP CX
    POP BX
    POP AX
    RET
PRINT_NUM ENDP

CODE ENDS
END START
