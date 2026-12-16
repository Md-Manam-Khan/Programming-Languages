; 18_String_Palindrome
; Check whether a five-character string is a palindrome.
; Target: 8086, MASM/TASM syntax, DOS .EXE program.

DATA SEGMENT
    TEXT DB 'LEVEL'
    PAL_MSG DB 'Palindrome$'
    NOT_PAL_MSG DB 'Not a palindrome$'
DATA ENDS

CODE SEGMENT
ASSUME CS:CODE, DS:DATA

START:
    MOV AX, DATA
    MOV DS, AX

    LEA SI, TEXT
    LEA DI, TEXT + 4
    MOV CX, 2

CHECK_LOOP:
    MOV AL, [SI]
    CMP AL, [DI]
    JNE NOT_PALINDROME
    INC SI
    DEC DI
    LOOP CHECK_LOOP

    LEA DX, PAL_MSG
    JMP SHOW_RESULT

NOT_PALINDROME:
    LEA DX, NOT_PAL_MSG

SHOW_RESULT:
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
