// Start: 2026-12-06 14:51:00
// End: 2026-12-06 15:14:00

class WordDictionary {
    private static final int ALPHABET_COUNT = 'z' - 'a' + 1;

    private final Node root;

    public WordDictionary() {
        this.root = new Node();
    }
    
    public void addWord(final String word) {
        Node current = this.root;
        final int len = word.length();
        for (int i = 0; i < len; ++i) {
            final char c = word.charAt(i);
            final int index = c - 'a';
            if (current.nexts[index] == null) {
                current.nexts[index] = new Node();
                current.nextAlphabetFlags |= 1 << index;
            }
            current = current.nexts[index];
        }
        current.isTerminal = true;
    }
    
    public boolean search(final String word) {
        return searchRecursive(word, word.length(), 0, this.root);
    }

    private static boolean searchRecursive(final String word, final int len, final int at, final Node currentOrNull) {
        if (currentOrNull == null) {
            return false;
        }
        if (at >= len) {
            return currentOrNull != null && currentOrNull.isTerminal;
        }

        final char c = word.charAt(at);

        if (c >= 'a' && c <= 'z') {
            final int index = c - 'a';
            return searchRecursive(word, len, at + 1, currentOrNull.nexts[index]);

        } else if (c >= '.') {
            int flags = currentOrNull.nextAlphabetFlags;
            while (flags != 0) {
                final int alphabetIndex = Integer.numberOfTrailingZeros(flags);
                flags &= flags - 1;
                final Node nextOrNull = currentOrNull.nexts[alphabetIndex];
                if (nextOrNull != null && searchRecursive(word, len, at + 1, nextOrNull)) {
                    return true;
                }
            }
        }

        return false;
    }

    class Node {
        private final Node[] nexts;
        private boolean isTerminal;
        private int nextAlphabetFlags;

        public Node() {
            this.nexts = new Node[ALPHABET_COUNT];
            this.isTerminal = false;
            this.nextAlphabetFlags = 0;
        }
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */
