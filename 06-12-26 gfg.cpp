class Solution {
public:
    vector<vector<int>> findAncestors(vector<vector<int>>& adj) {
        int n = adj.size();
        vector<int> indegree(n, 0);
        vector<vector<int>> ans(n);
        vector<bitset<1000>> ancestors(n);
        for (int u = 0; u < n; u++) {
            for (int v : adj[u]) {
                indegree[v]++;
            }
        }
        queue<int> q;
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.push(i);
            }
        }
        while (!q.empty()) {
            int u = q.front();
            q.pop();
            for (int v : adj[u]) {
                ancestors[v].set(u);
                ancestors[v] |= ancestors[u];
                if (--indegree[v] == 0) {
                    q.push(v);
                }
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (ancestors[i].test(j)) {
                    ans[i].push_back(j);
                }
            }
        }
        return ans;
    }
};
