
class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long d = (long) r - l;
        if (n > 2L * d + 1) {
            return new int[]{-1};
        }
        int[] ans = new int[n];
        int peak = (int) Math.max(1L, n - 1L - d);
        for (int i = 0; i <= peak; i++) {
            ans[i] = r - peak + i;
        }
        for (int i = peak + 1; i < n; i++) {
            ans[i] = r - (i - peak);
        }
        return ans;
    }
}
