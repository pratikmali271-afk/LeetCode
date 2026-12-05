class Solution {
    // int[][] dp;
    // public int Solve(int i, int j, int[] arr){
    //     if(i > j) return 0;
    //     if(dp[i][j] != -1) return dp[i][j];

    //     int mini = Integer.MAX_VALUE;
    //     for(int idx = i; idx <= j; idx++){
    //         int cost = arr[j + 1] - arr[i - 1] + Solve(i, idx - 1, arr) + Solve(idx + 1, j, arr);
    //         mini = Math.min(mini, cost);
    //     }

    //     return dp[i][j] = mini;
    // }
    public int minCost(int n, int[] cuts) {
        Arrays.sort(cuts);

        int[] arr = new int[cuts.length + 2];
        arr[0] = 0;
        arr[arr.length - 1] = n;
        
        for(int i = 1; i < arr.length - 1; i++){
            arr[i] = cuts[i - 1];
        }

        int[][] dp = new int[cuts.length + 2][cuts.length + 2];

        for(int i = arr.length - 2; i >= 1; i--){
            for(int j = 1; j <= arr.length - 2; j++){
                if(i > j) continue;

                int mini = Integer.MAX_VALUE;
                for(int idx = i; idx <= j; idx++){
                    int cost = arr[j + 1] - arr[i - 1] + dp[i][idx - 1] + dp[idx + 1][j];
                    mini = Math.min(mini, cost);
                }
                dp[i][j] = mini;
            }
        }
        return dp[1][arr.length - 2];
    }
}