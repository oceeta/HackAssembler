public class Code {
    public String dest(String dest) {
        switch (dest) {
            case "":
                return "000";
            case "M":
                return "001";
            case "D":
                return "010";
            case "DM":
            case "MD":
                return "011";
            case "A":
                return "100";
            case "AM":
            case "MA":
                return "101";
            case "AD":
            case "DA":
                return "110";
            case "ADM":
            case "AMD":
            case "MAD":
            case "MDA":
            case "DAM":
            case "DMA":
                return "111";
            default:
                return null;
        }
    }

    /*
    * FOR COMP
    * 1. if comp contains M, then first bit = 1, else 0
    * 2. if comp contains D, then second bit = 0, else 1
    * 3. Let's join the two conditions together:
    *   a. if comp contains M && comp contains D, then out = 10
    *       - D + M = 10 00010
    *       - D - M = 10 10011
    *       - M - D = 10 00111
    *       - D & M = 10 00000
    *       - D | M = 10 10101
    *   b. if comp contains M && !(comp contains D), then out = 11
    *       - M     = 11 10000
    *       - !M    = 11 10001
    *       - -M    = 11 10011
    *       - M + 1 = 11 10111
    *       - M - 1 = 11 10010
    *   --------------------------------------------------------------
    *   c. if !(comp contains M) && comp contains D, then out = 00
    *       - D     = 00 01100
    *       - !D    = 00 01101
    *       - -D    = 00 01111
    *       - D + 1 = 00 11111
    *       - D - 1 = 00 01110
    *      --------------------
    *       - D + A = 00 00010
    *       - D - A = 00 10011
    *       - A - D = 00 00111
    *       - D & A = 00 00000
    *       - D | A = 00 10101
    *   d. if !(comp contains M) && !(comp contains D), then out = 01
    *       - A     = 01 10000
    *       - !A    = 01 10001
    *       - -A    = 01 10011
    *       - A + 1 = 01 10111
    *       - A - 1 = 01 10010
    *      --------------------
    *       - 0     = 01 01010
    *       - 1     = 01 11111
    *       - -1    = 01 11010
    *
    * */
    public String comp(String comp) {
        String[] singleLetterExceptD = {"10000", "10001", "10011", "10111", "10010"};
        String[] dAndAnother = {"00010", "10011", "00111", "00000", "10101"};
        String[] firstTwoBits = {"10", "11", "00", "01"};
        String[] singleLetterForD = {"01100", "01101", "01111", "11111", "01110"};

        if (comp.contains("M") && comp.contains("D")) {
            if (comp.contains("+")) {
                return firstTwoBits[0] + dAndAnother[0];
            } else if (comp.contains("-") && comp.startsWith("D")) {
                return firstTwoBits[0] + dAndAnother[1];
            } else if (comp.contains("-") && comp.startsWith(("M"))) {
                return firstTwoBits[0] + dAndAnother[2];
            } else if (comp.contains("&")) {
                return firstTwoBits[0] + dAndAnother[3];
            } else {
                return firstTwoBits[0] + dAndAnother[4];
            }
        } else if (comp.contains("M") && !(comp.contains("D"))) {
            if (comp.length() == 1) {
                return firstTwoBits[1] + singleLetterExceptD[0];
            } else if (comp.startsWith("!")) {
                return firstTwoBits[1] + singleLetterExceptD[1];
            } else if (comp.startsWith("-")) {
                return firstTwoBits[1] + singleLetterExceptD[2];
            } else if (comp.contains("+")) {
                return firstTwoBits[1] + singleLetterExceptD[3];
            } else {
                return firstTwoBits[1] + singleLetterExceptD[4];
            }
        } else if (!(comp.contains("M")) && comp.contains("D")) {
            if (comp.length() == 1) {
                return firstTwoBits[2] + singleLetterForD[0];
            } else if (comp.startsWith("!")) {
                return firstTwoBits[2] + singleLetterForD[1];
            } else if (comp.startsWith("-")) {
                return firstTwoBits[2] + singleLetterForD[2];
            } else if (comp.contains("+") && comp.contains("1")) {
                return firstTwoBits[2] + singleLetterForD[3];
            } else if (comp.contains("-") && comp.contains("1")) {
                return firstTwoBits[2] + singleLetterForD[4];
            } else if (comp.contains("A")) {
                if (comp.contains("+")) {
                    return firstTwoBits[2] + dAndAnother[0];
                } else if (comp.contains("-") && comp.startsWith("D")) {
                    return firstTwoBits[2] + dAndAnother[1];
                } else if (comp.contains("-") && comp.startsWith(("A"))) {
                    return firstTwoBits[2] + dAndAnother[2];
                } else if (comp.contains("&")) {
                    return firstTwoBits[2] + dAndAnother[3];
                } else {
                    return firstTwoBits[2] + dAndAnother[4];
                }
            }
        } else {
            if (comp.contains("A")) {
                if (comp.length() == 1) {
                    return firstTwoBits[3] + singleLetterExceptD[0];
                } else if (comp.startsWith("!")) {
                    return firstTwoBits[3] + singleLetterExceptD[1];
                } else if (comp.startsWith("-")) {
                    return firstTwoBits[3] + singleLetterExceptD[2];
                } else if (comp.contains("+")) {
                    return firstTwoBits[3] + singleLetterExceptD[3];
                } else if (comp.contains("-") && comp.contains("1")) {
                    return firstTwoBits[3] + singleLetterExceptD[4];
                }
            } else {
                if (comp.equals("0")) {
                    return firstTwoBits[3] + "01010";
                } else if (comp.equals("1")) {
                    return firstTwoBits[3] + "11111";
                } else {
                    return firstTwoBits[3] + "11010";
                }
            }
        }
        return "";
    }

    public String jump(String jump) {
        switch (jump) {
            case "":
                return "000";
            case "JGT":
                return "001";
            case "JEQ":
                return "010";
            case "JGE":
                return "011";
            case "JLT":
                return "100";
            case "JNE":
                return "101";
            case "JLE":
                return "110";
            case "JMP":
                return "111";
            default:
                return null;
        }
    }
}
