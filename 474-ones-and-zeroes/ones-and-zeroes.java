class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        int a = strs.length;
        int[][] xy = new int[a][2];

        for (int index = 0; index < a; index++) {
            for (char c : strs[index].toCharArray()) {
                xy[index][c - '0']++;
            }
        }

        int[][] dp = new int[m + 1][n + 1];

        for (int index = 0; index < a; index++) {
            int zero = xy[index][0];
            int one = xy[index][1];

            for (int i = m; i >= zero; i--) {
                for (int j = n; j >= one; j--) {
                    if (dp[i - zero][j - one] + 1 > dp[i][j]) {
                        dp[i][j] = dp[i - zero][j - one] + 1;
                    }
                }
            }
        }

        return dp[m][n];
    }
}