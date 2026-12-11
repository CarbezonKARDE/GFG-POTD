import java.util.*;
class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int[] firstBFS = bfs(0, adj, V);
        int farthest1 = firstBFS[0];
        int[] secondBFS = bfs(farthest1, adj, V);
        return secondBFS[1];
    }
    private int[] bfs(int start, ArrayList<ArrayList<Integer>> adj, int V) {
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[V];
        int[] dist = new int[V];
        q.offer(start);
        visited[start] = true;
        while (!q.isEmpty()) {
            int node = q.poll();
            for (int nei : adj.get(node)) {
                if (!visited[nei]) {
                    visited[nei] = true;
                    dist[nei] = dist[node] + 1;
                    q.offer(nei);
                }
            }
        }
        int maxNode = start;
        int maxDist = 0;

        for (int i = 0; i < V; i++) {
            if (dist[i] > maxDist) {
                maxDist = dist[i];
                maxNode = i;
            }
        }
        return new int[]{maxNode, maxDist};
    }
}
