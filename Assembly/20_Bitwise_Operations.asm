; 20_Bitwise_Operations
; Demonstrate AND, OR, XOR and NOT on byte values.
; Target: 8086, MASM/TASM syntax, DOS .EXE program.

DATA SEGMENT
    VALUE1 DB 0F0H
    VALUE2 DB 0CCH
    RESULT_AND DB ?
    RESULT_OR DB ?
    RESULT_XOR DB ?
    RESULT_NOT DB ?
DATA ENDS

CODE SEGMENT
ASSUME CS:CODE, DS:DATA

START:
    MOV AX, DATA
    MOV DS, AX

    MOV AL, VALUE1
    AND AL, VALUE2
    MOV RESULT_AND, AL

    MOV AL, VALUE1
    OR AL, VALUE2
    MOV RESULT_OR, AL

    MOV AL, VALUE1
    XOR AL, VALUE2
    MOV RESULT_XOR, AL

    MOV AL, VALUE1
    NOT AL
    MOV RESULT_NOT, AL

    ; Display the four results in hexadecimal is not implemented here;
    ; this example leaves them in memory for inspection in a debugger.
    MOV AX, 4C00H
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
