; 09_Largest_Of_Three
; Find the largest of three unsigned byte values.
; Target: 8086, MASM/TASM syntax, DOS .EXE program.

DATA SEGMENT
    FIRST DB 34
    SECOND DB 81
    THIRD DB 56
DATA ENDS

CODE SEGMENT
ASSUME CS:CODE, DS:DATA

START:
    MOV AX, DATA
    MOV DS, AX

    MOV AL, FIRST
    CMP AL, SECOND
    JAE CHECK_THIRD
    MOV AL, SECOND

CHECK_THIRD:
    CMP AL, THIRD
    JAE DISPLAY_MAX
    MOV AL, THIRD

DISPLAY_MAX:
    MOV AH, 0
    CALL PRINT_NUM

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
