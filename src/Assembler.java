import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Assembler {
    static Code cd = new Code();
    static SymbolTable st = new SymbolTable();

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java Test path/to/file.asm");
            return;
        }

        String inputPath = args[0];
        String outputPath = inputPath.replace(".asm", ".hack");

        try {
            Parser ps = new Parser(inputPath); // first pass
            Parser ps2 = new Parser(inputPath); // second pass
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {

                // first pass to get where labels are defined
                int lineCounter = 0;
                while (ps.hasMoreLines()) {
                    ps.advance();
                    if (ps.instructionType().equals("L_INSTRUCTION")) {
                        st.addEntry(ps.symbol(), lineCounter);
                        lineCounter--;
                    }
                    lineCounter++;
                }

                // second pass to translate to binary
                short variableAddress = 16;
                while (ps2.hasMoreLines()) {
                    ps2.advance();

                    String binaryLine = null;

                    if (ps2.instructionType().equals("A_INSTRUCTION")) {
                        if (!Character.isDigit(ps2.symbol().charAt(0))) {
                            if (!st.contains(ps2.symbol())) {
                                st.addEntry(ps2.symbol(), variableAddress);
                                variableAddress++;
                            }
                            String binaryNumber = Integer.toString(st.getAddress(ps2.symbol()));
                            binaryLine = convertAtoBinary(binaryNumber);
                        } else {
                            binaryLine = convertAtoBinary(ps2.symbol());
                        }
                    } else if (ps2.instructionType().equals("C_INSTRUCTION")) {
                        binaryLine = convertCtoBinary(ps2.comp(), ps2.dest(), ps2.jump());
                    }
                    if (binaryLine != null) {
                        writer.write(binaryLine);
                        writer.newLine();
                    }
                }
                System.out.println("Assembly complete. Created: " + outputPath);
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static String padding(String binaryNumber) {
        String padding = "";
        if (binaryNumber.length() < 15) {
            for (byte i = 0; i < 15 - binaryNumber.length(); i++) {
                padding += "0";
            }
        }
        return padding;
    }

    public static String convertAtoBinary(String symbol) {
        String convertedSymbolBinary = Integer.toBinaryString(Integer.parseInt(symbol));
        return "0" + padding(convertedSymbolBinary) + convertedSymbolBinary;
    }

    public static String convertCtoBinary(String comp, String dest, String jump) {
        String instruction = cd.comp(comp) + cd.dest(dest) + cd.jump(jump);
        return "111" + instruction;
    }
}
