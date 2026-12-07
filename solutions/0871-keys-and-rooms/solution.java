// Start: 2026-12-07 15:08:58
// End: 2026-12-07 15:43:16

class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        final int roomCount = rooms.size();
        final boolean[] ownRoomKeys = new boolean[roomCount];
        final boolean[] visitedRooms = new boolean[roomCount];        
        final Stack<Integer> stack = new Stack<>();

        ownRoomKeys[0] = true;

        for (int roomId = roomCount - 1; roomId >= 0; --roomId) {
            if (!ownRoomKeys[roomId]) {
                continue;
            }

            stack.push(roomId);
            while (!stack.isEmpty()) {
                final int key = stack.pop();
                ownRoomKeys[key] = true;

                if (visitedRooms[key]) {
                    continue;
                }
                visitedRooms[key] = true;
                
                for (final int nextKey : rooms.get(key)) {
                    if (!visitedRooms[nextKey]) {
                        stack.push(nextKey);
                    }
                }
            }
        }

        for (int roomId = roomCount - 1; roomId >= 0; --roomId) {
            if (!visitedRooms[roomId]) {
                return false;
            }
        }

        return true;
    }
}
