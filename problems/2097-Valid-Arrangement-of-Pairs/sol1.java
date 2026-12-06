// ==========================================================
// 2097. Valid Arrangement of Pairs
// Difficulty : Hard
// Language   : Java
// Solution   : #1
// Runtime    : 191 ms (Beats 48%)
// Memory     : 275.8 MB (Beats 38%)
// Link       : https://leetcode.com/problems/valid-arrangement-of-pairs/
// ==========================================================

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Stack<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate degrees
        for (int[] pair : pairs) {
            int start = pair[0];
            int end = pair[1];

            graph.computeIfAbsent(start, k -> new Stack<>()).push(end);

            degree.put(start, degree.getOrDefault(start, 0) + 1);
            degree.put(end, degree.getOrDefault(end, 0) - 1);
        }

        // Find starting node
        int startNode = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                startNode = node;
                break;
            }
        }

        // Find Eulerian path
        List<Integer> path = new ArrayList<>();
        dfs(startNode, graph, path);

        // Reverse path
        Collections.reverse(path);

        // Convert nodes into pairs
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }

    private void dfs(int node, Map<Integer, Stack<Integer>> graph,
                     List<Integer> path) {

        Stack<Integer> stack = graph.get(node);

        while (stack != null && !stack.isEmpty()) {
            int next = stack.pop();
            dfs(next, graph, path);
        }

        path.add(node);
    }
}
