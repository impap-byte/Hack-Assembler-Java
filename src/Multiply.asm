//A basic custom program to test the assembler that multiplies R0 and R1. Includes comments, custom and built-in labels.
    @R0 //Read R0 and put it in register D.
    D=M
       
    @i  //Allocate mem to a new var i and assign it the data in reg D (R0)
    M=D

    @R2
    M=0

(LOOP) //A primitive for loop
    @i
    D=M

    @END 
    D;JLE //goto END if i is lower than 0

    @R1
    D=M

    @R2 
    M=D+M //Increase the value inside R2 by the value in register D(R1)

    @i
    M=M-1 //Decrease i by 1

    @LOOP
    0;JMP

(END)
    @END
    0;JMP