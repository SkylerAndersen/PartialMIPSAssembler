import java.util.HashMap;
import java.util.Stack;

public class Instruction {
    private String sourceCode;
    private Stack<String> order;
    private String opcode;
    private String asm;
    public Instruction (String sourceCode) {
        this.sourceCode = sourceCode;
        order = new Stack<>();
        HashMap<String,String> paramsToArgs = getConversions();
        populateOrder();
        asm = convertASM(paramsToArgs);
    }

    private String convertASM (HashMap<String,String> paramsToArgs) {
        StringBuilder output = new StringBuilder(opcode);
        output.append(" ");

        while (!order.isEmpty()) {
            String param = order.pop();
            output.append(paramsToArgs.get(param));
            if (!order.isEmpty())
                output.append(", ");
        }
        return output.toString();
    }

    private void populateOrder () {
        String order = AssemblerCodes.valueOf(opcode).getOrder();
        if (order.isEmpty())
            return;
        order = "," + order.substring(0,order.length()-1);
        int pos;
        while ((pos = order.lastIndexOf(',')) != -1) {
            this.order.push(order.substring(pos+1));
            order = order.substring(0,pos);
        }
    }

    private HashMap<String,String> getConversions () {
        HashMap<String,String> output = new HashMap<>();
        String rsBin = null, rtBin = null, rdBin = null, saBin = null,
                immBin = null, offsetBin = null, targetBin = null;
        char type = 'i';

        // copy binary parts from string
        if (sourceCode.substring(0, 6).equals("000000"))
            type = 'r';
        else if (sourceCode.substring(0, 6).equals("000010") || sourceCode.substring(0, 6).equals("000011")) {
            type = 'j';
        }
        String opcodeBin = (type == 'r') ? sourceCode.substring(sourceCode.length() - 6) : sourceCode.substring(0, 6);
        switch (type) {
            case 'r':
                rsBin = sourceCode.substring(6, 11);
                rtBin = sourceCode.substring(11, 16);
                rdBin = sourceCode.substring(16, 21);
                saBin = sourceCode.substring(21, 26);
                break;
            case 'i':
                rsBin = sourceCode.substring(6, 11);
                rtBin = sourceCode.substring(11, 16);
                immBin = sourceCode.substring(16, 32);
                offsetBin = immBin;
                break;
            case 'j':
                targetBin = sourceCode.substring(6);
                break;
        }

        // get opcode
        opcode = DisassemblerCodes.valueOf(type + opcodeBin).getLanguageComponent();

        // populate hash map
        if (rsBin != null) { output.put("rs",DisassemblerCodes.valueOf("b" + rsBin).getLanguageComponent()); }
        if (rtBin != null) { output.put("rt",DisassemblerCodes.valueOf("b" + rtBin).getLanguageComponent()); }
        if (rdBin != null) { output.put("rd",DisassemblerCodes.valueOf("b" + rdBin).getLanguageComponent()); }
        if (saBin != null) { output.put("sa","" + Integer.parseInt(saBin,2)); }
        if (immBin != null) {
            boolean isNegative = immBin.charAt(0) == '1';
            if (isNegative) {
                StringBuilder binary = new StringBuilder();
                for (int i = 0; i < immBin.length()-1; i++) {
                    if (immBin.charAt(i) == '1')
                        binary.append('0');
                    else
                        binary.append('1');
                }
                int absImm = Integer.parseInt(binary.toString(),2) + 1;
                output.put("imm","" + (-1 * absImm));
            } else {
                output.put("imm","" + Integer.parseInt(immBin,2));
            }
        }
        if (offsetBin != null) { output.put("offset",output.get("imm")); }
        if (targetBin != null) { output.put("target","" + Integer.parseInt(targetBin,2)); }

        return output;
    }
    public String getAsm () {
        return asm;
    }
}
