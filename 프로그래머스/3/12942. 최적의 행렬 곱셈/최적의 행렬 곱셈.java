class Solution {
    public int solution(int[][] matrix_sizes) {
        int n = matrix_sizes.length;
        int[][] dp = new int[n][n];
        
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;
                
                for (int k = i; k < j; k++) {
                    long cost = (long) dp[i][k]
                            + dp[k + 1][j]
                            + (long) matrix_sizes[i][0] * matrix_sizes[k][1] * matrix_sizes[j][1];

                    if (cost < dp[i][j]) {
                        dp[i][j] = (int) cost;
                    }
                }
            }
        }

        return dp[0][n - 1];
    }
}