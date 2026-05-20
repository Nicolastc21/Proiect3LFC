public class Production {
    private int id;
    private String left;
    private String[] right;

    public Production(int id, String left, String... right) {
        this.id = id;
        this.left = left;
        this.right = right;
    }

    public int getId() { return id; }
    public String getLeft() { return left; }

    public boolean producesTerminal(String terminal) {
        return right.length == 1 && right[0].equals(terminal);
    }

    public boolean producesNonTerminals(String B, String C) {
        return right.length == 2 && right[0].equals(B) && right[1].equals(C);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Regula ").append(id).append(": ").append(left).append(" ->");
        
        for (String r : right) {
            sb.append(" ").append(r);
        }
        return sb.toString();
    }
}