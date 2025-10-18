enum AssemblerCodes {
    ADD("rd,rs,rt,","000000rsrtrd00000100000"),
    ADDI("rt,rs,imm,","001000rsrtimm"),
    SUB("rd,rs,rt,","000000rsrtrd00000100010"),
    MUL("rd, rs,rt,","000000rsrtrd00000011000"),
    LW("rt,offset,rs,","100011rsrtoffset"),
    SW("rt,offset,rs,","101011rsrtoffset"),
    BEQ("rs,rt,offset,","000100rsrtoffset"),
    BNE("rs,rt,offset,","000101rsrtoffset"),
    J("target,","000010target"),
    JAL("target,","000011target"),
    JR("rs,","000000rs000000000000000001000"),
    SLT("rd,rs,rt,","000000rsrtrd00000101010"),
    ZERO("","00000"),
    AT("","00001"),
    V0("","00010"),
    V1("","00011"),
    A0("","00100"),
    A1("","00101"),
    A2("","00110"),
    A3("","00111"),
    T0("","01000"),
    T1("","01001"),
    T2("","01010"),
    T3("","01011"),
    T4("","01100"),
    T5("","01101"),
    T6("","01110"),
    T7("","01111"),
    S0("","10000"),
    S1("","10001"),
    S2("","10010"),
    S3("","10011"),
    S4("","10100"),
    S5("","10101"),
    S6("","10110"),
    S7("","10111"),
    T8("","11000"),
    T9("","11001"),
    K0("","11010"),
    K1("","11011"),
    GP("","11100"),
    SP("","11101"),
    FP("","11110"),
    RA("","11111");
    private final String binary;
    private final String order;
    AssemblerCodes(String order, String binary) {
        this.order = order;
        this.binary = binary;
    }

    public String getBinary () {
        return binary;
    }

    public String getOrder () {
        return order;
    }
}