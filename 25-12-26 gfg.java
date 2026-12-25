
class Solution {
    static final long MOD = 1000000007L;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;

        long[] dp = new long[n + 1];

        for (int i = 0; i < k; i++) {
            dp[i] = arr[i] % MOD;
        }

        long product = 1;

        for (int i = 0; i < k; i++) {
            product = (product * dp[i]) % MOD;
        }

        for (int i = k; i <= n; i++) {
            dp[i] = product;

            product = (product * dp[i]) % MOD;
            product = (product * modInverse(dp[i - k])) % MOD;
        }

        return (int) dp[n];
    } // Missing brace was here

    static long modInverse(long x) {
        return power(x, MOD - 2);
    }

    static long power(long base, long exp) {
        long result = 1;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * base) % MOD;
            }

            base = (base * base) % MOD;
            exp >>= 1;
        }

        return result;
    }
}
