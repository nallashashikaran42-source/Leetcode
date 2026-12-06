
import java.util.*;

class Solution {
    Map<Integer, Queue<Integer>> graph = new HashMap<>();
    Map<Integer, Integer> degree = new HashMap<>();

    List<int[]> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        // Build graph and calculate degrees
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new LinkedList<>()).offer(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Find Eulerian path
        dfs(start);

        // Reverse result
        Collections.reverse(result);

        return result.toArray(new int[result.size()][]);
    }

    private void dfs(int node) {

        Queue<Integer> neighbors = graph.get(node);

        while (neighbors != null && !neighbors.isEmpty()) {
            int next = neighbors.poll();
            dfs(next);
            result.add(new int[]{node, next});
        }
    }
}
