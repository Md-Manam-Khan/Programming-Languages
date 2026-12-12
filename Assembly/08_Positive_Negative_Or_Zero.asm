; 08_Positive_Negative_Or_Zero
; Classify a signed byte using CMP and conditional jumps.
; Target: 8086, MASM/TASM syntax, DOS .EXE program.

DATA SEGMENT
    NUMBER DB -7
    POS_MSG DB 'Positive$'
    NEG_MSG DB 'Negative$'
    ZERO_MSG DB 'Zero$'
DATA ENDS

CODE SEGMENT
ASSUME CS:CODE, DS:DATA

START:
    MOV AX, DATA
    MOV DS, AX

    MOV AL, NUMBER
    CMP AL, 0
    JL IS_NEGATIVE
    JE IS_ZERO

    LEA DX, POS_MSG
    JMP SHOW

IS_NEGATIVE:
    LEA DX, NEG_MSG
    JMP SHOW

IS_ZERO:
    LEA DX, ZERO_MSG

SHOW:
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
