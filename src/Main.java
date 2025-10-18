public class Main {
    public static void main (String[] args) {
        // paths
        String home = System.getProperty("user.home");
        String input = home + "/desktop/program.asm";
        String bin = home + "/desktop/program.bin";
        String mhc = home + "/desktop/program.mhc";
        String output = home + "/desktop/reassembled.asm";

        // assembler and disassembler
        Assembler.assembleFile(input,bin,mhc);
        Disassembler.disassembleFile(mhc,output);
    }
}