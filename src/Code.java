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
        return "";
    }
}
