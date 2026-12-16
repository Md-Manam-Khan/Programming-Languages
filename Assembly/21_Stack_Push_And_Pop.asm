; 21_Stack_Push_And_Pop
; Push three values and pop them in last-in-first-out order.
; Target: 8086, MASM/TASM syntax, DOS .EXE program.

DATA SEGMENT

DATA ENDS

CODE SEGMENT
ASSUME CS:CODE, DS:DATA

START:
    MOV AX, DATA
    MOV DS, AX

    MOV AX, 1111H
    PUSH AX
    MOV AX, 2222H
    PUSH AX
    MOV AX, 3333H
    PUSH AX

    POP BX             ; BX = 3333H
    POP CX             ; CX = 2222H
    POP DX             ; DX = 1111H

    ; Inspect BX, CX and DX in a debugger.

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
