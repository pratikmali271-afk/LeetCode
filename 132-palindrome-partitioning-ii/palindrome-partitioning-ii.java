
import java.util.Arrays;

class Solution {
    int[] dp;
    boolean[][] isPal;

    public int Solve(int i, String s) {
        if (i == s.length()) return 0;

        if (dp[i] != -1) return dp[i];

        int mini = Integer.MAX_VALUE;

        for (int j = i; j < s.length(); j++) {
            if (isPal[i][j]) {
                int cost = 1 + Solve(j + 1, s);
                mini = Math.min(mini, cost);
            }
        }

        return dp[i] = mini;
    }

    public int minCut(String s) {
        int n = s.length();

        dp = new int[n];
        Arrays.fill(dp, -1);

        isPal = new boolean[n][n];

        // Precompute palindrome substrings
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    if (j - i <= 2 || isPal[i + 1][j - 1]) {
                        isPal[i][j] = true;
                    }
                }
            }
        }
        return Solve(0, s) - 1;
    }
}
