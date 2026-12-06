// Start: 2026-12-06 15:43:04
// End: 2026-12-06 16:39:14

class Solution {
    private Folder root = new Folder("/");

    public List<String> removeSubfolders(final String[] pathFolders) {
        for (final String path : pathFolders) {
            add(path);
        }

        List<String> paths = new ArrayList<String>(pathFolders.length);
        traversePreOrderRecursive(paths, this.root);

        return paths;
    }

    private static void traversePreOrderRecursive(final List<String> outPaths, final Folder current) {
        if (current.isTerminal) {
            outPaths.add(current.fullPath);
            return;
        }

        for (final Map.Entry<String, Folder> entry : current.subFolders.entrySet()) {
            traversePreOrderRecursive(outPaths, entry.getValue());
        }
    }

    private void add(final String path) {
        Folder current = this.root;
        final StringBuilder sb = new StringBuilder(100);
        final int len = path.length();

        for (int i = 1; i < len; ++i) {
            final char c = path.charAt(i);
            if (c >= 'a' && c <= 'z') {
                sb.append(c);
            } else if (c == '/') {
                final String name = sb.toString();
                if (!current.subFolders.containsKey(name)) {
                    current.subFolders.put(name, new Folder(path.substring(0, i)));
                }
                current = current.subFolders.get(name);
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {
            final String terminalName = sb.toString();
            if (!current.subFolders.containsKey(terminalName)) {
                current.subFolders.put(terminalName, new Folder(path));
            }
            current = current.subFolders.get(terminalName);
        }
        current.isTerminal = true;
    }

    class Folder {
        private final String fullPath;
        private final HashMap<String, Folder> subFolders;
        private boolean isTerminal;

        public Folder(final String fullPath) {
            this.fullPath = fullPath;
            this.subFolders = new HashMap<>();
            this.isTerminal = false;
        }
    }
}
