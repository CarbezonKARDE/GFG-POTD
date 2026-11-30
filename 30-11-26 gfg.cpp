class Solution {
public:
    int countPaths(vector<vector<int>> &adj, int u, int v) {
        const int MOD = 1e9 + 7;
        int n = adj.size();
        vector<int> indegree(n, 0);
        for (int i = 0; i < n; i++) {
            for (int node : adj[i]) {
                indegree[node]++;
            }
        }
        queue<int> q;
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.push(i);
            }
        }
        vector<long long> dp(n, 0);
        dp[u] = 1;
        while (!q.empty()) {
            int node = q.front();
            q.pop();
            for (int nei : adj[node]) {
                dp[nei] = (dp[nei] + dp[node]) % MOD;
                indegree[nei]--;
                if (indegree[nei] == 0) {
                    q.push(nei);
                }
            }
        }
        return dp[v];
    }
};
