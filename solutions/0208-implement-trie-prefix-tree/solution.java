class Trie {
    private static final int ALPHABET_COUNT = 'z' - 'a' + 1;

    private Node root;

    public Trie() {
        this.root = new Node();
    }
    
    public void insert(final String word) {
        Node current = this.root;
        final int len = word.length();
        for (int i = 0; i < len; ++i) {
            final char c = word.charAt(i);
            final int index = c - 'a';
            if (current.nexts[index] == null) {
                current.nexts[index] = new Node();
            }
            current = current.nexts[index];
        }
        current.isTerminal = true;
    }
    
    public boolean search(final String word) {
        Node nodeOrNull = findOrNull(word);
        return nodeOrNull != null && nodeOrNull.isTerminal;
    }
    
    public boolean startsWith(final String prefix) {
        Node nodeOrNull = findOrNull(prefix);
        return nodeOrNull != null;
    }

    private Node findOrNull(final String word) {
        Node currentOrNull = this.root;
        final int len = word.length();
        for (int i = 0; i < len && currentOrNull != null; ++i) {
            final char c = word.charAt(i);
            final int index = c - 'a';
            currentOrNull = currentOrNull.nexts[index];
        }
        return currentOrNull;
    }

    class Node {
        private final Node[] nexts;
        private boolean isTerminal;

        public Node() {
            this.nexts = new Node[ALPHABET_COUNT];
            this.isTerminal = false;
        }
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */
