class Pair implements Comparable<Pair> {
    int node, weight;
    Pair(int node, int weight) {
        this.node = node;
        this.weight = weight;
    }
    @Override
    public int compareTo(Pair p) {
        return Integer.compare(this.weight, p.weight);
    }
}
class Solution {
    private int dijkstra(int src, int dest,
                         int V,
                         ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        dist[src] = 0;
        pq.add(new Pair(src, 0));
        while (!pq.isEmpty()) {
            Pair p = pq.poll();
            int u = p.node;
            int d = p.weight;
            if (d > dist[u]) continue;
            for (ArrayList<Integer> nei : adj.get(u)) {
                int v = nei.get(0);
                int w = nei.get(1);
                if (dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    pq.add(new Pair(v, dist[v]));
                }
            }
        }
        return dist[dest];
    }
    public int findMinCycle(
        ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        int ans = Integer.MAX_VALUE;
        for (int u = 0; u < V; u++) {
            for (int i = 0; i < adj.get(u).size(); i++) {
                ArrayList<Integer> edge = adj.get(u).get(i);
                int v = edge.get(0);
                int w = edge.get(1);
                adj.get(u).remove(i);
                int reverseIndex = -1;
                for (int j = 0; j < adj.get(v).size(); j++) {
                    ArrayList<Integer> rev = adj.get(v).get(j);
                    if (rev.get(0) == u && rev.get(1) == w) {
                        reverseIndex = j;
                        break;
                    }
                }
                if (reverseIndex != -1) {
                    adj.get(v).remove(reverseIndex);
                }
                int dist = dijkstra(u, v, V, adj);
                if (dist != Integer.MAX_VALUE) {
                    ans = Math.min(ans, dist + w);
                }
                adj.get(u).add(i, edge);
                if (reverseIndex != -1) {
                    adj.get(v).add(reverseIndex,
                        new ArrayList<>(Arrays.asList(u, w)));
                }
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
