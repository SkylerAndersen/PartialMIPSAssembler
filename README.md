# MIPS Partial Assembler/Disassembler

**STATUS**:
This project does not currently have any production builds. The source code is available for interested parties who want to see how MIPS can be assembled or disassembled.

**Scope**:
MIPS contains 111 basic instructions (last I checked), but emulators popular outside of MIPS Systems often include pseudo-instructions. These can be recgognized in *Mars* by checking carefully which lines of assembly are being executed. For the purposes of this project, only 56 of the most common instructions are supported, including no pseudo instructions.

**Execution Instructions**:
Just donwload the source code and run it in from your IDE of choice in Java Version 20. Assemble and Disassemble methods expect paths to the files you want to assemble or disassemble, and output paths. Main already has assemble and disassemble method calls, so you can simply edit the paths if you so please.
