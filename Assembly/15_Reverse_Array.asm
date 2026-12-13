; 15_Reverse_Array
; Reverse five byte values in place using two pointers.
; Target: 8086, MASM/TASM syntax, DOS .EXE program.

DATA SEGMENT
    VALUES DB 1, 2, 3, 4, 5
DATA ENDS

CODE SEGMENT
ASSUME CS:CODE, DS:DATA

START:
    MOV AX, DATA
    MOV DS, AX

    LEA SI, VALUES
    LEA DI, VALUES + 4
    MOV CX, 2

SWAP_LOOP:
    MOV AL, [SI]
    MOV BL, [DI]
    MOV [SI], BL
    MOV [DI], AL
    INC SI
    DEC DI
    LOOP SWAP_LOOP

    ; Display the reversed values as single decimal digits.
    LEA SI, VALUES
    MOV CX, 5

DISPLAY_LOOP:
    MOV DL, [SI]
    ADD DL, '0'
    MOV AH, 02H
    INT 21H
    MOV DL, ' '
    MOV AH, 02H
    INT 21H
    INC SI
    LOOP DISPLAY_LOOP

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
