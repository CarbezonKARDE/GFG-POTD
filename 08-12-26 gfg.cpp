class Solution {
public:
    int primMST(vector<vector<vector<int>>> &adj) {
        int V = adj.size();
        vector<bool> visited(V, false);
        priority_queue<
            pair<int, int>,
            vector<pair<int, int>>,
            greater<pair<int, int>>
        > pq;
        pq.push({0, 0});
        int mstWeight = 0;
        while (!pq.empty()) {
            auto [weight, u] = pq.top();
            pq.pop();
            if (visited[u])
                continue;
            visited[u] = true;
            mstWeight += weight;
            for (auto &edge : adj[u]) {
                int v = edge[0];
                int w = edge[1];
                if (!visited[v]) {
                    pq.push({w, v});
                }
            }
        }
        return mstWeight;
    }
};
