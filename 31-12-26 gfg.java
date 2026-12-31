class Solution {
    public ArrayList<Integer> rotation(int n) {
        ArrayList<Integer> ans = new ArrayList<>(
            Collections.nCopies(n, 0)
        );
        int[] bit = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            bit[i] = i & -i;
        }
        int pos = 0;
        for (int k = 1; k <= n; k++) {
            int remaining = n - k + 1;
            pos = (pos + k) % remaining;
            int target = pos + 1;
            int idx = 0;
            for (int step = Integer.highestOneBit(n);
                 step > 0; step >>= 1) {
                int next = idx + step;
                if (next <= n && bit[next] < target) {
                    idx = next;
                    target -= bit[next];
                }
            }
            idx++;
            ans.set(idx - 1, k);
            for (int j = idx; j <= n; j += j & -j) {
                bit[j]--;
            }
        }
        return ans;
    }
}
