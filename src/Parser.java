import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Parser {
    private final BufferedReader reader;
    private  String currentLine = "(LOOP)";

    public Parser(String inputFile) throws IOException {
        this.reader = new BufferedReader(new FileReader(inputFile));
    }

    public boolean hasMoreLines() throws IOException {
        return reader.ready();
    }

    public void advance() throws IOException {
        currentLine = reader.readLine();
        if (!currentLine.contains("//")){
            currentLine = currentLine.trim();
        }
    }

    public String instructionType() {
        if (currentLine.startsWith("@")) {
            return "A_INSTRUCTION";
        } else if (currentLine.startsWith("(")) {
            return "L_INSTRUCTION";
        } else {
            return "C_INSTRUCTION";
        }
    }

    public String symbol() {
        if (instructionType().equals("A_INSTRUCTION")) {
            return currentLine.substring(1);
        } else if (instructionType().equals("L_INSTRUCTION")) {
            return currentLine.substring(1, currentLine.indexOf(")"));
        } else {
            return "";
        }
    }

    public String dest() {
        if (currentLine.contains("=")) {
            return currentLine.substring(0, currentLine.indexOf("="));
        } else {
            return "";
        }
    }

    public String comp() {
        if (!dest().isEmpty() && jump().isEmpty()) {
            return currentLine.substring(currentLine.indexOf("=") + 1);
        } else if (dest().isEmpty() && !jump().isEmpty()) {
            return currentLine.substring(0, currentLine.indexOf(";"));
        } else if (!dest().isEmpty() && jump().isEmpty()) {
            return currentLine.substring(currentLine.indexOf("=") + 1, currentLine.indexOf(";"));
        } else {
            return currentLine;
        }
    }

    public String jump() {
        if (currentLine.contains(";")) {
            return currentLine.substring(currentLine.indexOf(";") + 1);
        } else {
            return "";
        }
    }
}
