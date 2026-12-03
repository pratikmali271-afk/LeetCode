class Solution {
    int[][] dp;
    public int Solve(int i, int j, int[] nums) {
        if (i > j) return 0;
        if(dp[i][j] != -1) return dp[i][j];

        int maxi = Integer.MIN_VALUE;
        for (int k = i; k <= j; k++) {
            int steps = nums[i - 1] * nums[k] * nums[j + 1] + Solve(i, k - 1, nums) + Solve(k + 1, j, nums);

            maxi = Math.max(maxi, steps);
        }
        return dp[i][j] = maxi;
    }

    public int maxCoins(int[] nums) {
        int n = nums.length;

        int[] arr = new int[n + 2];
        arr[0] = 1;
        arr[n + 1] = 1;

        for (int i = 0; i < n; i++) {
            arr[i + 1] = nums[i];
        }

        dp = new int[n + 1][n + 1];
        for(int i = 0; i < n + 1; i++){
            Arrays.fill(dp[i], -1);
        }
        return Solve(1, n, arr);
    }
}