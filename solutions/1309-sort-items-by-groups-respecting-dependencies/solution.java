// Start: 2026-12-12 19:38:34
// Start2: 2026-12-13 17:37:43
// End: 2026-12-13 18:54:03

class Solution {
    private static final int INDEPENDENT_GROUP = 40000;

    public int[] sortItems(final int n, final int m, final int[] groups, final List<List<Integer>> beforeItems) {
        final ArrayList<ArrayList<Integer>> groupMap = new ArrayList<>();
        final HashMap<Integer, HashSet<Integer>> graphGroups = new HashMap<>();
        for (int i = 0; i < m; ++i) {
            groupMap.add(new ArrayList<Integer>());
            graphGroups.put(i, new HashSet<Integer>());
        }

        final ArrayList<ArrayList<Integer>> graphItems = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            graphItems.add(new ArrayList<Integer>());

            int group = groups[i];
            if (group < 0) {
                group = INDEPENDENT_GROUP + i;
                if (!graphGroups.containsKey(group)) {
                    graphGroups.put(group, new HashSet<Integer>());
                }
            } else {
                groupMap.get(group).add(i);
            }
        }

        for (int to = 0; to < n; ++to) {
            int groupTo = groups[to];
            if (groupTo < 0) {
                groupTo = INDEPENDENT_GROUP + to;
            }

            for (final int from : beforeItems.get(to)) {
                int groupFrom = groups[from];
                if (groupFrom < 0) {
                    groupFrom = INDEPENDENT_GROUP + from;
                }

                if (groupFrom == groupTo) {
                    graphItems.get(from).add(to);
                } else {
                    graphGroups.get(groupFrom).add(groupTo);
                }
            }
        }

        final ArrayList<Integer> groupOrders = new ArrayList<>(graphGroups.size());
        final HashSet<Integer> visiting = new HashSet<>();
        final HashSet<Integer> visited = new HashSet<>();
        for (final int group : graphGroups.keySet()) {
            if (!dfsGroupPostOrderRecursive(groupOrders, graphGroups, visiting, visited, group)) {
                return new int[]{};
            }
        }

        visiting.clear();
        visited.clear();

        final Stack<Integer> stackItems = new Stack<>();
        final int[] itemOrders = new int[n];
        int size = 0;

        for (int i = groupOrders.size() - 1; i >= 0; --i) {
            final int group = groupOrders.get(i);

            if (group >= INDEPENDENT_GROUP) {
                final int item = group - INDEPENDENT_GROUP;
                itemOrders[size++] = item;

            } else {
                for (final int item : groupMap.get(group)) {
                    if (!dfsItemPostOrderRecursive(stackItems, graphItems, visiting, visited, item)) {
                        return new int[]{};
                    }
                }
                while (!stackItems.isEmpty()) {
                    itemOrders[size++] = stackItems.pop();
                }
            }
        }

        return itemOrders;
    }

    private static boolean dfsGroupPostOrderRecursive(final ArrayList<Integer> outGroupOrders, final HashMap<Integer, HashSet<Integer>> graphGroups, final HashSet<Integer> visiting, final HashSet<Integer> visited, final int currentGroup) {

        if (visiting.contains(currentGroup)) {
            return false;
        }

        if (visited.contains(currentGroup)) {
            return true;
        }

        visiting.add(currentGroup);
        {
            for (final int next : graphGroups.get(currentGroup)) {
                if (!dfsGroupPostOrderRecursive(outGroupOrders, graphGroups, visiting, visited, next)) {
                    return false;
                }
            }
        }
        visiting.remove(currentGroup);

        visited.add(currentGroup);

        outGroupOrders.add(currentGroup);

        return true;
    }

    private static boolean dfsItemPostOrderRecursive(final Stack<Integer> outStack, final ArrayList<ArrayList<Integer>> graphItems, final HashSet<Integer> visiting, final HashSet<Integer> visited, final int currentItem) {

        if (visiting.contains(currentItem)) {
            return false;
        }

        if (visited.contains(currentItem)) {
            return true;
        }

        visiting.add(currentItem);
        {
            for (final int next : graphItems.get(currentItem)) {
                if (!dfsItemPostOrderRecursive(outStack, graphItems, visiting, visited, next)) {
                    return false;
                }
            }
        }
        visiting.remove(currentItem);

        visited.add(currentItem);

        outStack.push(currentItem);

        return true;
    }
}
