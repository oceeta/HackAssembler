# The Hack Assembler
A command-line tool for translating instructions written in the Hack assembly language to binary according to the
Hack instruction set. This is a project implemented in Java as part of the Nand2Tetris course which teaches people how
to build a general-purpose computer from first principles. You can check out Nand2Tetris at https://nand2tetris.org/. If
you are interested in completing the course as well, it is completely free.

# Usage
1. **Prerequisite:** Install [Java 11 or newer.](https://www.oracle.com/java/technologies/downloads/)
2. Clone this repo:
   ```
   git clone https://github.com/oceeta/HackAssembler.git
   ```
## How to run (Linux/macOS)
1. To run the assembler, first make the given `run.sh` file executable:
   ``` bash
   chmod +x run.sh
   ```
2. Run the assembler:
   ``` bash
   ./run.sh /path/to/file.asm
   ```
3. If the file is found, the Assembler will create a new `.hack` file in the same directory as your source file.
   If a `.hack` file already exists, running this command will overwrite the existing file.

## How to run (Windows)
1. Open Command Prompt in the project root.
2. Run: 
   ```
   run.bat path/to/file.asm
   ```
   
**NOTE:** The project includes test programs written in the Hack assembly language in the `Test/` directory.

# The Hack Instruction Set
The complete instruction set for the Hack CPU can be found in the book, _The Elements of Computing Systems: Building a
Modern Computer from First Principles_ by Noam Nisan and Shimon Schocken, the creators of the aforementioned 
Nand2Tetris course.

For ease of reference, a copy of the full Hack instruction set is also provided here, as follows:

The Hack assembly language features two types of instructions (A and C). An A-instruction is of the general form `@xxx`
where `xxx` is a value between 0 and 32767, while a C-instruction is of the general form `dest=comp;jump` 
(comp is mandatory. When there is no `dest`, the `=` is omitted; when there is no `jump`, the `;` is omitted).

When translated into binary, an A-instruction takes the form of a 16-bit instruction `0vvvvvvvvvvvvvvv` where `v`
is the 15-bit value of `xxx`. C-instructions take the form of `1xxaccccccdddjjj` where `xx` means the bits are ignored
(in practice, they are just set to 1 by convention). `a`, `c`, `d`, and `j` are all control bits that make the Hack
CPU perform certain operations as outlined in the Hack instruction set. Of particular interest, the `c` bits represent
various inputs to the Arithmetic and Logic Unit (ALU) contained in the Hack CPU. Those inputs are `zx`, `nx`, `zy`,
`ny`, `f`, and `no`.

`zx` means "Make the `x` input 0"

`nx` means "negate `x`"

`zy` means "Maxe the `y` input 0"

`ny` means "negate `y`"

`f` performs an addition if set to 1. Otherwise, it performs a bitwise AND operation

`no` means "negate the output of the ALU"

In the place of `x` and `y` inputs, we have `D` and either `A` or
`M` (which register will be used depends on the `a` control bit)

## `comp`
| `comp` | `a` | `c` | `c` | `c` | `c` | `c` | `c` |
| ------ | --- | --- | --- | --- | --- | --- | --- |
| `0`    | 0   | 1   | 0   | 1   | 0   | 1   | 0   |
| `1`    | 0   | 1   | 1   | 1   | 1   | 1   | 1   |
| `-1`   | 0   | 1   | 1   | 1   | 0   | 1   | 0   |
| `D`    | 0   | 0   | 0   | 1   | 1   | 0   | 0   |
| `!D`   | 0   | 0   | 0   | 1   | 1   | 0   | 1   |
| `-D`   | 0   | 0   | 0   | 1   | 1   | 1   | 1   |
| `D+1`  | 0   | 0   | 1   | 1   | 1   | 1   | 1   |
| `D-1`  | 0   | 0   | 0   | 1   | 1   | 1   | 0   |
| `A`    | 0   | 1   | 1   | 0   | 0   | 0   | 0   |
| `!A`   | 0   | 1   | 1   | 0   | 0   | 0   | 1   |
| `-A`   | 0   | 1   | 1   | 0   | 0   | 1   | 1   |
| `A+1`  | 0   | 1   | 1   | 0   | 1   | 1   | 1   |
| `A-1`  | 0   | 1   | 1   | 0   | 0   | 1   | 0   |
| `D+A`  | 0   | 0   | 0   | 0   | 0   | 1   | 0   |
| `D-A`  | 0   | 0   | 1   | 0   | 0   | 1   | 1   |
| `A-D`  | 0   | 0   | 0   | 0   | 1   | 1   | 1   |
| `D&A`  | 0   | 0   | 0   | 0   | 0   | 0   | 0   |
| `D\|A` | 0   | 0   | 1   | 0   | 1   | 0   | 1   |
| `M`    | 1   | 1   | 1   | 0   | 0   | 0   | 0   |
| `!M`   | 1   | 1   | 1   | 0   | 0   | 0   | 1   |
| `-M`   | 1   | 1   | 1   | 0   | 0   | 1   | 1   |
| `M+1`  | 1   | 1   | 1   | 0   | 1   | 1   | 1   |
| `M-1`  | 1   | 1   | 1   | 0   | 0   | 1   | 0   |
| `D+M`  | 1   | 0   | 0   | 0   | 0   | 1   | 0   |
| `D-M`  | 1   | 0   | 1   | 0   | 0   | 1   | 1   |
| `M-D`  | 1   | 0   | 0   | 0   | 1   | 1   | 1   |
| `D&M`  | 1   | 0   | 0   | 0   | 0   | 0   | 0   |
| `D\|M` | 1   | 0   | 1   | 0   | 1   | 0   | 1   |


## `dest`
| `dest` | `d` | `d` | `d` | Effect: stores `comp` in:                |
| ------ | --- | --- | --- | ---------------------------------------- |
| `null` | 0   | 0   | 0   | `comp` is not stored                     |
| `M`    | 0   | 0   | 1   | `RAM[A]`                                 |
| `D`    | 0   | 1   | 0   | `D` register                             |
| `DM`   | 0   | 1   | 1   | `RAM[A]` and `D` register                |
| `A`    | 1   | 0   | 0   | `A` register                             |
| `AM`   | 1   | 0   | 1   | `A` register and `RAM[A]`                |
| `AD`   | 1   | 1   | 0   | `A` register and `D` register            |
| `ADM`  | 1   | 1   | 1   | `A` register, `D` register, and `RAM[A]` |

## `jump`
| `jump` | `j` | `j` | `j` | Effect:             |
| ------ | --- | --- | --- |---------------------|
| `null` | 0   | 0   | 0   | no jump             |
| `JGT`  | 0   | 0   | 1   | jump if `comp` > 0  |
| `JEQ`  | 0   | 1   | 0   | jump if `comp` = 0  |
| `JGE`  | 0   | 1   | 1   | jump if `comp` >= 0 |
| `JLT`  | 1   | 0   | 0   | jump if `comp` < 0  |
| `JNE`  | 1   | 0   | 1   | jump if `comp` != 0 |
| `JLE`  | 1   | 1   | 0   | jump if `comp` <= 0 |
| `JMP`  | 1   | 1   | 1   | unconditional jump  |


## Example
Consider the following program written in the Hack assembly language that adds two numbers (2 and 3) and stores the sum 
in RAM[0]:

``` Hack assembly
// Computes R0 = 2 + 3  (R0 refers to RAM[0])

@2
D=A
@3
D=D+A
@0
M=D
```

The binary equivalent of this code is:

``` Hack machine language
0000000000000010
1110110000010000
0000000000000011
1110000010010000
0000000000000000
1110001100001000
```

The Hack assembly language also allows for the use of labels, variables, and predefined symbols, as shown here:

```
// Draws a rectangle at the top-left corner of the screen.
// The rectangle is 16 pixels wide and R0 pixels high.
// Usage: Before executing, put a value in R0.

   // If (R0 <= 0) goto END else n = R0
   @R0
   D=M
   @END
   D;JLE 
   @n
   M=D
   // addr = base address of first screen row
   @SCREEN
   D=A
   @addr
   M=D
(LOOP)
   // RAM[addr] = -1
   @addr
   A=M
   M=-1
   // addr = base address of next screen row
   @addr
   D=M
   @32
   D=D+A
   @addr
   M=D
   // decrements n and loops
   @n
   MD=M-1
   @LOOP
   D;JGT
(END)
   @END
   0;JMP
```

# Implementation Details
To handle forward references (where a label is used before it is defined), this assembler employs a two-pass design:
1. Pass 1 (Symbol Mapping): The assembler scans the source code to identify all labels (e.g., (LOOP)). It maps these
   labels to their respective instruction memory (ROM) addresses in a symbol table.
2. Pass 2 (Translation): The assembler resets the parser and performs the actual translation. It resolves symbolic
   addresses (labels and variables) using the symbol table and converts C-instructions into their 16-bit binary 
   equivalents.

# Features
1. Symbolic Support: Automatically handles predefined symbols (SCREEN, KBD, R0-R15), user-defined labels, and variables.
2. Variable Allocation: Dynamically assigns user variables to RAM starting at address 16 according to the Hack specification.
3. Error Handling: Efficiently skips comments and whitespace to focus purely on executable logic.

# Testing
This implementation has been verified against the official Nand2Tetris project files (`Add.asm`, `Max.asm`, `Rect.asm`, 
and `Pong.asm`), achieving 100% binary parity with the provided comparison files.
