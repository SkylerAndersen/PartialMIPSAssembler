import java.util.ArrayList;
import java.util.HashMap;
public class Assembler {
    public static void assembleFile (String inputPath, String binOutputPath, String mhcOutputPath) {
        String[] programASM = extractInstructions(FileHandler.read(inputPath));
        StringBuilder binaryString = new StringBuilder();
        for (String line : programASM) {
            binaryString.append(convertLine(line));
        }
        FileHandler.write(binaryString.toString(),binOutputPath);
        FileHandler.write(binaryString.toString(),mhcOutputPath);
    }
    private static String[] extractInstructions (String programASM) {
        programASM = (programASM.charAt(programASM.length()-1) == '\n') ? programASM : programASM + "\n";
        ArrayList<String> output = new ArrayList<>();
        int i = 0;

        while (i < programASM.length() && programASM.indexOf('\n',i) != -1) {
            String line = programASM.substring(i,programASM.indexOf('\n',i));
            i = programASM.indexOf('\n',i)+1;
            boolean isInstruction = !(line.length() < 2 ||
                    (line.charAt(0) == '#' || line.charAt(line.length()-1) == ':'));
            int end = (line.indexOf('#') != -1) ? line.indexOf('#') : line.length();

            if (isInstruction) {
                String instruction = line.substring(0,end) + "\n";

                // replace parenthesis with commas
                for (int j = 0; j < instruction.length(); j++) {
                    boolean isParenthesis = (instruction.charAt(j) == '(' || instruction.charAt(j) == ')');
                    instruction = isParenthesis ? instruction.substring(0,j) + ',' + instruction.substring(j+1) : instruction;
                }

                output.add(instruction);
            }
        }

        return output.toArray(new String[0]);
    }

    private static String convertLine (String line) {
        HashMap<String,String> paramsToArgs = getConversions(line);
        String opcode = line.substring(0,line.indexOf(' '));

        // convert types to binary
        String bitfield = AssemblerCodes.valueOf(opcode.toUpperCase()).getBinary();
        for (int i = 0; i < bitfield.length(); i++) {
            switch (bitfield.charAt(i)) {
                case 'r', 's':
                    String register = bitfield.substring(i, i + 2);
                    bitfield = bitfield.substring(0, i) + paramsToArgs.get(register) + bitfield.substring(i + 2);
                    break;
                case 'i':
                    String immediate = bitfield.substring(i, i + 3);
                    bitfield = bitfield.substring(0, i) + paramsToArgs.get(immediate) + bitfield.substring(i + 3);
                    break;
                case 't', 'o':
                    String largeVal = bitfield.substring(i, i + 6);
                    bitfield = bitfield.substring(0, i) + paramsToArgs.get(largeVal) + bitfield.substring(i + 6);
                    break;
            }
        }

        return bitfield;
    }

    private static HashMap<String,String> getConversions (String line) {
        line = line + ",";
        String orderString = AssemblerCodes.valueOf(line.substring(0,line.indexOf(' ')).toUpperCase()).getOrder();
        ArrayList<String> parameters = new ArrayList<>();
        ArrayList<String> arguments = new ArrayList<>();
        HashMap<String,String> output = new HashMap<>();

        // get parameter order && arguments
        int pos = 0;
        while (orderString.indexOf(',',pos) != -1) {
            parameters.add(orderString.substring(pos,orderString.indexOf(',',pos)));
            pos = orderString.indexOf(',',pos)+1;
        }
        pos = line.indexOf(' ')+1;
        while (pos != 0 && line.indexOf(',',pos) != -1) {
            arguments.add(line.substring(pos,line.indexOf(',',pos)));
            pos = line.indexOf(',',pos)+1;
        }

        // convert arguments to binary
        for (int i = 0; i < parameters.size(); i++) {
            arguments.set(i,convertItem(arguments.get(i),parameters.get(i)));
        }

        // output
        for (int i = 0; i < parameters.size(); i++) {
            output.put(parameters.get(i),arguments.get(i));
        }
        return output;
    }

    private static String convertItem (String item, String type) {
        if (type.charAt(0) == 'r') { // register
            String register = item.strip().substring(1);
            return AssemblerCodes.valueOf(register.toUpperCase()).getBinary();
        } else if (type.equals("sa")) { // shift amount
            String binary16Bit = sixteenBitBinary(Long.parseLong(item.strip()));
            return binary16Bit.toString().substring(11);
        } else if (type.equals("imm") || type.equals("offset")) { // immediate or offset
            item = item.strip();
            boolean isNegative = (item.charAt(0) == '-');
            long immediate = isNegative ? Long.parseLong(item.substring(1)) : Long.parseLong(item);
            String unsignedBinary = sixteenBitBinary(immediate);

            // fix negative
            StringBuilder output = new StringBuilder();
            if (item.charAt(0) == '-') {
                for (int i = 1; i < unsignedBinary.length(); i++)
                    output.append((unsignedBinary.charAt(i) == '1') ? '0' : '1');
                output.append('0');
                output.setCharAt(0,'1');
            } else {
                output.append(unsignedBinary);
            }

            return output.toString();
        } else { // target
            String low16Bits = sixteenBitBinary(Long.parseLong(item.strip()));
            return "0000000000" + low16Bits;
        }
    }
    private static String sixteenBitBinary (long decimal) {
        StringBuilder binary = new StringBuilder("0000000000000000");
        int place = 0;
        long placeValue = 32768;
        while (decimal > 0) {
            if (decimal >= placeValue) {
                binary.setCharAt(place,'1');
                decimal -= placeValue;
            }
            placeValue /= 2;
            place++;
        }
        return binary.toString();
    }
}
