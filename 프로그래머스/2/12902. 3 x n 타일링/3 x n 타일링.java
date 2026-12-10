class Solution {
    private static final long MOD = 1_000_000_007L;

    public int solution(int n) {
        if (n % 2 == 1) {
            return 0;
        }
        if (n == 2) {
            return 3;
        }

        long[] dp = new long[n + 1];
        dp[0] = 1;
        dp[2] = 3;

        for (int i = 4; i <= n; i += 2) {
            long val = (4L * dp[i - 2]) - dp[i - 4];
            dp[i] = ((val % MOD) + MOD) % MOD;
        }

        return (int) dp[n];
    }
}