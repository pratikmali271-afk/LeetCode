import java.util.Arrays;

class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;

        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        int maxi = 1;
        for(int idx = 0; idx < n; idx++){
            for(int prev = 0; prev < idx; prev++){
                if(nums[prev] < nums[idx]){
                    dp[idx] = Math.max(1 + dp[prev], dp[idx]);
                }
            }
            maxi = Math.max(maxi, dp[idx]);
        }
        return maxi;
    }
}