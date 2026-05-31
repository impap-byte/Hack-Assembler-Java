//Multiplies R0 and R1
    @R0 //Read R0 and put it in register D
    D=M
       
    @i  //Allocate mem to a new var i and assign it the data in reg D (R0)
    M=D

    @R2
    M=0

(LOOP)
    @i
    D=M

    @END
    D;JLE

    @R1
    D=M

    @R2
    M=D+M

    @i
    M=M-1

    @LOOP
    0;JMP

(END)
    @END
    0;JMP