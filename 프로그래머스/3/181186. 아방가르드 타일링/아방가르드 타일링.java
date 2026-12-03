class Solution {
    private static final long MOD = 1_000_000_007L;

    public int solution(int n) {
        if (n == 1) return 1;
        if (n == 2) return 3;
        if (n == 3) return 10;

        long[] dp = new long[Math.max(n + 1, 7)];
        dp[0] = 1;
        dp[1] = 1;
        dp[2] = 3;
        dp[3] = 10;
        dp[4] = 23;
        dp[5] = 62;
        dp[6] = 170;
        
        for (int i = 7; i <= n; i++) {
            long val = dp[i - 1]
                    + (2L * dp[i - 2]) % MOD
                    + (6L * dp[i - 3]) % MOD
                    + dp[i - 4]
                    - dp[i - 6];

            dp[i] = ((val % MOD) + MOD) % MOD;
        }

        return (int) dp[n];
    }
}