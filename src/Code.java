public class Code {
    public String dest(String dest) {
        return switch (dest) {
            case "" -> "000";
            case "M" -> "001";
            case "D" -> "010";
            case "DM" -> "011";
            case "A" -> "100";
            case "AM" -> "101";
            case "AD" -> "110";
            case "ADM" -> "111";
            default -> null;
        };
    }

    public String comp(String comp) {
        return "";
    }

    public String jump(String jump) {
        return switch (jump) {
            case "" -> "000";
            case "JGT" -> "001";
            case "JEQ" -> "010";
            case "JGE" -> "011";
            case "JLT" -> "100";
            case "JNE" -> "101";
            case "JLE" -> "110";
            case "JMP" -> "111";
            default -> null;
        };
    }
}
