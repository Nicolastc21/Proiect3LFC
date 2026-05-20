public class Main {
    public static void main(String[] args) {
        Grammar grammar = new Grammar("S");

        grammar.addRule("S", "S", "S");
        grammar.addRule("S", "X", "Y");
        grammar.addRule("S", "b");
        grammar.addRule("X", "X", "S");
        grammar.addRule("Y", "Y", "S");
        grammar.addRule("X", "a");
        grammar.addRule("Y", "b");

        grammar.displayRules();

        String wordToAnalyze = "abbab";

        Algorithm cyk = new Algorithm(grammar);
        cyk.analyzeWord(wordToAnalyze);
    }
}