enum DisassemblerCodes {
    r100000("ADD"),
    i001000("ADDI"),
    r100010("SUB"),
    r011000("MUL"),
    i100011("LW"),
    i101011("SW"),
    i000100("BEQ"),
    i000101("BNE"),
    j000010("J"),
    j000011("JAL"),
    r001000("JR"),
    r101010("SLT"),
    b00000("$zero"),
    b00001("$at"),
    b00010("$v0"),
    b00011("$v1"),
    b00100("$a0"),
    b00101("$a1"),
    b00110("$a2"),
    b00111("$a3"),
    b01000("$t0"),
    b01001("$t1"),
    b01010("$t2"),
    b01011("$t3"),
    b01100("$t4"),
    b01101("$t5"),
    b01110("$t6"),
    b01111("$t7"),
    b10000("$s0"),
    b10001("$s1"),
    b10010("$s2"),
    b10011("$s3"),
    b10100("$s4"),
    b10101("$s5"),
    b10110("$s6"),
    b10111("$s7"),
    b11000("$t8"),
    b11001("$t9"),
    b11010("$k0"),
    b11011("$k1"),
    b11100("$gp"),
    b11101("$sp"),
    b11110("$fp"),
    b11111("$ra");
    private final String languageComponent;
    DisassemblerCodes (String languageComponent) {
        this.languageComponent = languageComponent;
    }

    public String getLanguageComponent () {
        return languageComponent;
    }
}