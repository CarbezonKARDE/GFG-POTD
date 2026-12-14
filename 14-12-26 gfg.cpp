class Solution {
public:
    void dfs1(int u, vector<vector<int>>& adj,
              vector<int>& vis, vector<int>& order) {
        vis[u] = 1;
        for (int v : adj[u]) {
            if (!vis[v])
                dfs1(v, adj, vis, order);
        }
        order.push_back(u);
    }
    void dfs2(int u, vector<vector<int>>& rev,
              vector<int>& vis) {
        vis[u] = 1;
        for (int v : rev[u]) {
            if (!vis[v])
                dfs2(v, rev, vis);
        }
    }
    int reachableRooms(int n, vector<vector<int>>& gates) {
        vector<vector<int>> adj(n), rev(n);
        for (auto &e : gates) {
            int u = e[0] - 1;
            int v = e[1] - 1;

            adj[u].push_back(v);
            rev[v].push_back(u);
        }
        vector<int> vis(n, 0), order;
        for (int i = 0; i < n; i++) {
            if (!vis[i])
                dfs1(i, adj, vis, order);
        }
        fill(vis.begin(), vis.end(), 0);
        vector<int> comp(n, -1);
        int sccCount = 0;
        for (int i = n - 1; i >= 0; i--) {
            int u = order[i];
            if (!vis[u]) {
                dfs2(u, rev, vis);
                sccCount++;
            }
        }
        vector<int> component(n, -1);
        fill(vis.begin(), vis.end(), 0);
        int id = 0;
        for (int i = n - 1; i >= 0; i--) {
            int u = order[i];
            if (!vis[u]) {
                vector<int> st = {u};
                vis[u] = 1;
                while (!st.empty()) {
                    int x = st.back();
                    st.pop_back();
                    component[x] = id;
                    for (int v : rev[x]) {
                        if (!vis[v]) {
                            vis[v] = 1;
                            st.push_back(v);
                        }
                    }
                }

                id++;
            }
        }
        vector<int> out(id, 0);
        vector<int> sz(id, 0);
        for (int i = 0; i < n; i++)
            sz[component[i]]++;
        for (auto &e : gates) {
            int u = e[0] - 1;
            int v = e[1] - 1;
            if (component[u] != component[v])
                out[component[u]]++;
        }
        int sink = -1;
        int count = 0;
        for (int i = 0; i < id; i++) {
            if (out[i] == 0) {
                sink = i;
                count++;
            }
        }
        return (count == 1) ? sz[sink] : 0;
    }
};
