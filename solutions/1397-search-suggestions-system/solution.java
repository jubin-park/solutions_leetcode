// Start: 2026-12-06 16:42:12
// End: 2026-12-06 17:40:23

class Solution {
    private final static int MAX_SUGGESTED_WORD_COUNT = 3;
    private final static int ALPHABET_COUNT = 'z' - 'a' + 1;

    private final Node root = new Node();

    public List<List<String>> suggestedProducts(final String[] products, final String searchWord) {
        for (final String product : products) {
            insert(product);
        }

        final int len = searchWord.length();
        final List<List<String>> totalSuggestions = new ArrayList<>(searchWord.length());

        for (int i = len - 1; i >= 0; --i) {
            final ArrayList<String> suggestions = new ArrayList<>(MAX_SUGGESTED_WORD_COUNT);
            totalSuggestions.add(suggestions);
        }

        Node startOrNull = this.root;
        for (int i = 0; i < len; ++i) {
            final List<String> suggestions = totalSuggestions.get(i);
            final int alphabetIndex = searchWord.charAt(i) - 'a';
            startOrNull = startOrNull.nexts[alphabetIndex];
            if (startOrNull == null) {
                break;
            }
            searchRecursive(suggestions, startOrNull);
        }

        return totalSuggestions;
    }

    private void searchRecursive(final List<String> outSuggestions, final Node current) {
        if (outSuggestions.size() >= MAX_SUGGESTED_WORD_COUNT) {
            return;
        }

        if (current.isTerminal) {
            outSuggestions.add(current.terminalName);
        }

        for (int i = 0; i < ALPHABET_COUNT && outSuggestions.size() < MAX_SUGGESTED_WORD_COUNT; ++i) {
            final Node nextOrNull = current.nexts[i];
            if (nextOrNull == null) {
                continue;
            }
            searchRecursive(outSuggestions, nextOrNull);    
        }
    }

    private void insert(final String word) {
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
        current.terminalName = word;
    }

    class Node {
        private final Node[] nexts;
        private String terminalName;
        private boolean isTerminal;

        public Node() {
            this.nexts = new Node[ALPHABET_COUNT];
            this.isTerminal = false;
        }
    }
}
