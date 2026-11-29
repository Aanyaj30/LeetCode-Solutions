// ==========================================================
// 2076. Process Restricted Friend Requests
// Difficulty : Hard
// Language   : Java
// Solution   : #1
// Runtime    : 70 ms (Beats 35%)
// Memory     : 46.4 MB (Beats 80%)
// Link       : https://leetcode.com/problems/process-restricted-friend-requests/
// ==========================================================

class Solution {
    int[] parent;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same group
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean allowed = true;

            // Check all restrictions
            for (int[] r : restrictions) {
                int x = find(r[0]);
                int y = find(r[1]);

                if ((pu == x && pv == y) || (pu == y && pv == x)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                parent[pu] = pv;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}