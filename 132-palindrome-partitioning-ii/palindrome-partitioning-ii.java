import java.util.Arrays;

class Solution {
    public int minCut(String s) {
        int n = s.length();

        boolean[][] isPal = new boolean[n][n];

        // 1. Precompute palindrome substrings
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    if (j - i <= 2 || isPal[i + 1][j - 1]) {
                        isPal[i][j] = true;
                    }
                }
            }
        }

        // 2. Tabulation
        int[] dp = new int[n + 1];
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            int mini = Integer.MAX_VALUE;
            for (int j = i; j < n; j++) {
                if (isPal[i][j]) {
                    int cost = 1 + dp[j + 1];
                    mini = Math.min(mini, cost);
                }
            }
            dp[i] = mini;
        }
        return dp[0] - 1;
    }
}