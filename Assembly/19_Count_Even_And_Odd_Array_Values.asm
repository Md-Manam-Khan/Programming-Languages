; 19_Count_Even_And_Odd_Array_Values
; Count even and odd values in an array.
; Target: 8086, MASM/TASM syntax, DOS .EXE program.

DATA SEGMENT
    VALUES DB 1, 2, 3, 4, 5, 6
    EVEN_MSG DB 'Even count = $'
    ODD_MSG DB 0DH,0AH,'Odd count = $'
DATA ENDS

CODE SEGMENT
ASSUME CS:CODE, DS:DATA

START:
    MOV AX, DATA
    MOV DS, AX

    LEA SI, VALUES
    MOV CX, 6
    XOR BX, BX       ; BL = even count, BH = odd count

COUNT_LOOP:
    MOV AL, [SI]
    TEST AL, 1
    JNZ IS_ODD
    INC BL
    JMP NEXT_VALUE

IS_ODD:
    INC BH

NEXT_VALUE:
    INC SI
    LOOP COUNT_LOOP

    LEA DX, EVEN_MSG
    MOV AH, 09H
    INT 21H
    MOV AL, BL
    MOV AH, 0
    CALL PRINT_NUM

    LEA DX, ODD_MSG
    MOV AH, 09H
    INT 21H
    MOV AL, BH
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
