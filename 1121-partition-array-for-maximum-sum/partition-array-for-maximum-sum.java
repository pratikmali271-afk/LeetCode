class Solution {
    int[] dp;
    public int Solve(int idx, int[] arr, int k){
        if(idx == arr.length) return 0;
        if(dp[idx] != -1) return dp[idx];

        int maxAns = Integer.MIN_VALUE;
        int len = 0;
        int maxi = Integer.MIN_VALUE;

        for(int j = idx; j < Math.min(arr.length, k + idx); j++){
            len++;
            maxi = Math.max(maxi, arr[j]);

            int sum = len*maxi + Solve(j + 1, arr, k);
            maxAns = Math.max(sum, maxAns);
        }

        return dp[idx] = maxAns;
    }
    public int maxSumAfterPartitioning(int[] arr, int k) {
        dp = new int[arr.length];
        Arrays.fill(dp, -1);
        return Solve(0, arr, k);
    }
}