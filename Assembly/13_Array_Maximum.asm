; 13_Array_Maximum
; Find the maximum value in a non-empty byte array.
; Target: 8086, MASM/TASM syntax, DOS .EXE program.

DATA SEGMENT
    NUMBERS DB 18, 42, 7, 91, 36
DATA ENDS

CODE SEGMENT
ASSUME CS:CODE, DS:DATA

START:
    MOV AX, DATA
    MOV DS, AX

    LEA SI, NUMBERS
    MOV AL, [SI]
    INC SI
    MOV CX, 4

CHECK_NEXT:
    CMP AL, [SI]
    JAE KEEP_MAX
    MOV AL, [SI]

KEEP_MAX:
    INC SI
    LOOP CHECK_NEXT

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
