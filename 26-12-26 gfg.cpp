class Solution {
public:
    int minDeques(vector<int>& arr) {
        int n = arr.size();
        vector<int> sorted = arr;
        sort(sorted.begin(), sorted.end());
        vector<int> pos(n + 1);
        for (int i = 0; i < n; i++) {
            int rank = lower_bound(sorted.begin(), sorted.end(),
                                   arr[i]) - sorted.begin() + 1;
            pos[rank] = i + 1;
        }
        vector<int> L(n + 1), R(n + 1);
        vector<int> st;
        for (int i = 1; i <= n; i++) {
            while (!st.empty() && pos[st.back()] > pos[i])
                st.pop_back();
            L[i] = st.empty() ? 0 : st.back();
            st.push_back(i);
        }
        st.clear();
        for (int i = n; i >= 1; i--) {
            while (!st.empty() && pos[st.back()] > pos[i])
                st.pop_back();
            R[i] = st.empty() ? n + 1 : st.back();
            st.push_back(i);
        }
        vector<vector<int>> bucket(n + 2);
        for (int i = 1; i <= n; i++) {
            bucket[R[i]].push_back(L[i]);
        }
        int sz = 1;
        while (sz < n + 1) sz <<= 1;
        const int INF = 1e9;
        vector<int> seg(2 * sz, INF);
        auto update = [&](int p, int val) {
            p += sz;
            seg[p] = val;
            for (p >>= 1; p; p >>= 1) {
                seg[p] = min(seg[p << 1],
                             seg[p << 1 | 1]);
            }
        };
        auto query = [&](int l, int r) {
            int ans = INF;
            l += sz;
            r += sz;
            while (l <= r) {
                if (l & 1)
                    ans = min(ans, seg[l++]);
                if (!(r & 1))
                    ans = min(ans, seg[r--]);
                l >>= 1;
                r >>= 1;
            }
            return ans;
        };
        vector<int> dp(n + 1, INF);
        dp[0] = 0;
        update(0, 0);
        int mx = 0;
        for (int r = 1; r <= n; r++) {
            for (int x : bucket[r]) {
                mx = max(mx, x);
            }
            dp[r] = 1 + query(mx, r - 1);
            update(r, dp[r]);
        }
        return dp[n];
    }
};
