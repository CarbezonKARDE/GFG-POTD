class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int V = adj.size();
        int[] color = new int[V];
        return solve(0, adj, color, m, V);
    }
    private boolean solve(int node, ArrayList<ArrayList<Integer>> adj,
                          int[] color, int m, int V) {
        if (node == V) {
            return true;
        }
        for (int c = 1; c <= m; c++) {
            boolean safe = true;
            for (int neighbor : adj.get(node)) {
                if (color[neighbor] == c) {
                    safe = false;
                    break;
                }
            }
            if (safe) {
                color[node] = c;
                if (solve(node + 1, adj, color, m, V)) {
                    return true;
                }
                color[node] = 0;
            }
        }
        return false;
    }
}
