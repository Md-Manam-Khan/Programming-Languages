; 06_Divide_Two_Numbers
; Unsigned byte division; AL=quotient and AH=remainder.
; Target: 8086, MASM/TASM syntax, DOS .EXE program.

DATA SEGMENT
    DIVIDEND DB 29
    DIVISOR DB 5
    QUOTIENT DB ?
    REMAINDER DB ?
    QUOTIENT_MSG DB 'Quotient = $'
    REMAINDER_MSG DB 0DH,0AH,'Remainder = $'
DATA ENDS

CODE SEGMENT
ASSUME CS:CODE, DS:DATA

START:
    MOV AX, DATA
    MOV DS, AX

    MOV AX, 0
    MOV AL, DIVIDEND
    MOV BL, DIVISOR
    DIV BL

    MOV QUOTIENT, AL
    MOV REMAINDER, AH

    LEA DX, QUOTIENT_MSG
    MOV AH, 09H
    INT 21H
    MOV AL, QUOTIENT
    MOV AH, 0
    CALL PRINT_NUM

    LEA DX, REMAINDER_MSG
    MOV AH, 09H
    INT 21H
    MOV AL, REMAINDER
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
