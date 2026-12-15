class Solution {
    public int getMoneyAmount(int n) {
        int[][] dp = new int[n + 2][n + 2];

        for (int lo = n - 1; lo >= 1; lo--) {
            for (int hi = lo + 1; hi <= n; hi++) {
                int best = Integer.MAX_VALUE;
                for (int k = lo; k < hi; k++) {
                    best = Math.min(best, k + Math.max(dp[lo][k - 1], dp[k + 1][hi]));
                }
                dp[lo][hi] = best;
            }
        }
        return dp[1][n];
    }
}