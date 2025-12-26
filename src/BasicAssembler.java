import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BasicAssembler {
    static Code cd = new Code();

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java Test path/to/file.asm");
            return;
        }

        String inputPath = args[0];
        String outputPath = inputPath.replace(".asm", ".hack");

        try {
            Parser ps = new Parser(inputPath);
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
                while (ps.hasMoreLines()) {
                    ps.advance();

                    String binaryLine = null;

                    if (ps.instructionType().equals("A_INSTRUCTION")) {
                        binaryLine = convertAtoBinary(ps.symbol());
                    } else if (ps.instructionType().equals("C_INSTRUCTION")) {
                        binaryLine = convertCtoBinary(ps.comp(), ps.dest(), ps.jump());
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
