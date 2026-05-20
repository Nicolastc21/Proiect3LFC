import java.util.*;

public class Grammar {
    private String startSymbol;
    private List<Production> productions;
    private int productionCount = 0;

    public Grammar(String startSymbol) {
        this.startSymbol = startSymbol;
        this.productions = new ArrayList<>();
    }

    public void addRule(String left, String... right) {
        productionCount++;
        productions.add(new Production(productionCount, left, right));
    }

    public String getStartSymbol() { return startSymbol; }

    public void displayRules() {
        System.out.println("nr de reguli: " + productions.size());
        System.out.println("Introdu regulile");
        
        for (Production p : productions) {
            System.out.println(p.toString());
        }
        System.out.println(); 
    }

    public List<String> findTerminalProducers(String terminal) {
        List<String> result = new ArrayList<>();
        for (Production p : productions) {
            if (p.producesTerminal(terminal)) {
                result.add(p.getLeft() + "(" + p.getId() + ")");
            }
        }
        return result;
    }

    public List<String> findPairProducers(String B, String C) {
        List<String> result = new ArrayList<>();
        for (Production p : productions) {
            if (p.producesNonTerminals(B, C)) {
                result.add(p.getLeft() + "(" + p.getId() + ")");
            }
        }
        return result;
    }
}