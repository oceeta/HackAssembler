import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Parser {
    private final Scanner reader;
    private String currentLine = null;
    private String nextLine;

    public Parser(String inputFile) throws IOException {
        this.reader = new Scanner(new FileReader(inputFile));
    }

    public boolean hasMoreLines() throws IOException {
        while (reader.hasNextLine()) {
            nextLine = reader.nextLine();
            if (nextLine.contains("//")) {
                nextLine = nextLine.substring(0, nextLine.indexOf("/")).trim();
            }
            if (!nextLine.isEmpty()) {
                nextLine = nextLine.trim();
                return true;
            }
        }
        return false;
    }

    public void advance() throws IOException {
        currentLine = nextLine;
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
            return currentLine.substring(1).trim();
        } else if (instructionType().equals("L_INSTRUCTION")) {
            return currentLine.substring(1, currentLine.indexOf(")")).trim();
        } else {
            return "";
        }
    }

    public String dest() {
        if (currentLine.contains("=")) {
            return currentLine.substring(0, currentLine.indexOf("=")).trim();
        } else {
            return "";
        }
    }

    public String comp() {
        if (!dest().isEmpty() && jump().isEmpty()) {
            return currentLine.substring(currentLine.indexOf("=") + 1).trim();
        } else if (dest().isEmpty() && !jump().isEmpty()) {
            return currentLine.substring(0, currentLine.indexOf(";")).trim();
        } else if (!dest().isEmpty() && !jump().isEmpty()) {
            return currentLine.substring(currentLine.indexOf("=") + 1, currentLine.indexOf(";")).trim();
        } else {
            return currentLine;
        }
    }

    public String jump() {
        if (currentLine.contains(";")) {
            return currentLine.substring(currentLine.indexOf(";") + 1).trim();
        } else {
            return "";
        }
    }
}
