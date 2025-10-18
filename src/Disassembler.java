import java.util.ArrayList;

public class Disassembler {
    public static void disassembleFile (String mhcPath, String asmPath) {
        ArrayList<Instruction> instructions = new ArrayList<>();
        StringBuilder output = new StringBuilder();
        String binaryString = FileHandler.read(mhcPath);

        // convert
        for (int i = 0; i < binaryString.length(); i += 32)
            instructions.add(new Instruction(binaryString.substring(i,i+32)));

        // output
        for (Instruction instruction : instructions) {
            output.append(instruction.getAsm().strip());
            output.append("\n");
        }
        FileHandler.write(output.toString(),asmPath);
    }
}
