import java.util.*;

public class Algorithm {
    private Grammar grammar;

    public Algorithm(Grammar grammar) {
        this.grammar = grammar;
    }

    public void analyzeWord(String inputWord) {
        int n = inputWord.length();
        @SuppressWarnings("unchecked")
        Set<String>[][] w = new HashSet[n][n + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= n; j++) {
                w[i][j] = new HashSet<>();
            }
        }

        System.out.println("Introdu cuvantul de verificat: " + inputWord + "\n");
        System.out.println(" CYK Table ");

        for (int i = 0; i < n; i++) {
            String letter = String.valueOf(inputWord.charAt(i));
            w[i][1].addAll(grammar.findTerminalProducers(letter));
        }

        for (int j = 2; j <= n; j++) {              
            for (int i = 0; i <= n - j; i++) {     
                for (int k = 1; k < j; k++) {       

                    Set<String> setB = w[i][k];             
                    Set<String> setC = w[i + k][j - k];      

                    for (String itemB : setB) {
                        for (String itemC : setC) {
                          
                            String cleanB = extractSymbol(itemB);
                            String cleanC = extractSymbol(itemC);

                            List<String> producers = grammar.findPairProducers(cleanB, cleanC);
                            w[i][j].addAll(producers);
                        }
                    }
                }
            }
        }

        displayTable(w, n);

    }
    private String extractSymbol(String text) {
        int parenIndex = text.indexOf('(');
        if (parenIndex != -1) {
            return text.substring(0, parenIndex);
        }
        return text;
    }

    private void displayTable(Set<String>[][] w, int n) {
        for (int len = 1; len <= n; len++) {
            System.out.printf("Length %d: ", len);
            
            for (int i = 0; i <= n - len; i++) {
                System.out.print(w[i][len].toString() + "  ");
            }
            System.out.println(); 
        }
    }
}