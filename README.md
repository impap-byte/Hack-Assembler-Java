# Hack Assembler

A custom, two-pass assembler written in Java that translates Hack Assembly Language (`.asm`) into 16-bit binary machine code (`.hack`).
This project was built as part of the The Elements of Computing Systems curriculum, also known as [NAND2Tetris](https://www.nand2tetris.org/).

## Features

* **Two-Pass Architecture:** Since assembly programs are allowed to use symbolic labels before the symbols are defined, this assembler uses a two-pass architecture that reads the code twice. The first pass generates the symbol table and generates no code. The second pass generates the final binary code.
* **Dynamic Symbol Allocation:** Automatically maps predefined symbols (like `SCREEN`, `KBD`, and `R0`-`R15`) and allocates memory in the second pass for user-defined variables starting at RAM address 16.
* **Parsing:** Automatically strips inline comments, ignores whitespace, and skips empty lines to prevent compilation errors.

## Project Structure

As instucted in the book, the assembler is broken down into four modules, each module representing a class in my Java implementation:

* `Main.java`: Orchestrates the assembly process. Runs the first pass to populate the symbol table, and executes the second pass to generate the final `.hack` file.
* `Parser.java`: Handles the unpacking of the `.asm` file. It breaks each instruction into its underlying components (A-commands, C-commands, or L-commands).
* `Code.java`: The translation engine. It converts the parsed assembly mnemonics (dest, comp, jump) into their corresponding binary string representations.
* `SymbolTable.java`: A hash-map-based data structure that stores and retrieves memory addresses for labels and variables.

## Execution
Run the assembler by passing the target .asm file as a command-line argument.
```bash
 java Main path/to/YourProgram.asm
```
If successful, the program will generate a YourProgram.hack file in the current directory containing the translated 16-bit machine code, ready to be loaded into the Hack CPU Emulator. A custom .asm file and .hack file generated from it can be found in this repository.
