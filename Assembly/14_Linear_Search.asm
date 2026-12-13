; 14_Linear_Search
; Search for KEY in an array; display its zero-based index or Not found.
; Target: 8086, MASM/TASM syntax, DOS .EXE program.

DATA SEGMENT
    NUMBERS DB 11, 22, 33, 44, 55
    KEY DB 44
    FOUND_MSG DB 'Found at index: $'
    NOT_FOUND_MSG DB 'Not found$'
DATA ENDS

CODE SEGMENT
ASSUME CS:CODE, DS:DATA

START:
    MOV AX, DATA
    MOV DS, AX

    LEA SI, NUMBERS
    MOV CX, 5
    XOR BX, BX

SEARCH_LOOP:
    MOV AL, [SI]
    CMP AL, KEY
    JE FOUND
    INC SI
    INC BX
    LOOP SEARCH_LOOP

    LEA DX, NOT_FOUND_MSG
    MOV AH, 09H
    INT 21H
    JMP SEARCH_END

FOUND:
    LEA DX, FOUND_MSG
    MOV AH, 09H
    INT 21H
    MOV AX, BX
    CALL PRINT_NUM

SEARCH_END:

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
