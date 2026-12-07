// ==========================================================
// 2086. Minimum Number of Food Buckets to Feed the Hamsters
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 87%)
// Memory     : 46.5 MB (Beats 32%)
// Link       : https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
// ==========================================================

class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 'H') {
                continue;
            }

            // Already fed by left bucket
            if (i > 0 && arr[i - 1] == 'B') {
                continue;
            }

            // Place bucket on right
            if (i + 1 < n && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                count++;
            }

            // Place bucket on left
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'B';
                count++;
            }

            // Cannot feed this hamster
            else {
                return -1;
            }
        }

        return count;
    }
}
