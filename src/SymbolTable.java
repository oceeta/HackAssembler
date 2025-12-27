import java.util.HashMap;

public class SymbolTable {
    private HashMap<String, Integer> symbolTable = new HashMap<>();
    public SymbolTable() {
        String[] predefined = {"SP", "LCL", "ARG", "THIS", "THAT", "SCREEN", "KBD"};
        for(int i = 0; i <= 15; i++) {
            symbolTable.put("R"+i, i);
        }
        for (int i = 0; i <= 4; i++) {
            symbolTable.put(predefined[i], i);
        }
        symbolTable.put(predefined[5], 16384);
        symbolTable.put(predefined[6], 24576);
    }

    public void addEntry(String symbol, int address) {
        symbolTable.put(symbol, address);
    }

    public boolean contains(String symbol) {
        return symbolTable.containsKey(symbol);
    }

    public int getAddress(String symbol) {
        return symbolTable.get(symbol);
    }
}
