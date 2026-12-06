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
        int[] dp = new int[arr.length + 1];
        
        for(int idx = arr.length - 1; idx >= 0; idx--){
            int maxAns = Integer.MIN_VALUE;
            int len = 0;
            int maxi = Integer.MIN_VALUE;

            for(int j = idx; j < Math.min(arr.length, k + idx); j++){
                len++;
                maxi = Math.max(maxi, arr[j]);

                int sum = len*maxi + dp[j + 1];
                maxAns = Math.max(sum, maxAns);
            }

            dp[idx] = maxAns;
        }
        return dp[0];
    }
}