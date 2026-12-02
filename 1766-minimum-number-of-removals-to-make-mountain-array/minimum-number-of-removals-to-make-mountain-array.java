class Solution {
    public int minimumMountainRemovals(int[] nums) {
        int n = nums.length;

        int[] dp1 = new int[n];
        int[] dp2 = new int[n];
        Arrays.fill(dp1, 1);
        Arrays.fill(dp2, 1);

        for(int i = 0; i < n; i++){
            for(int prev = 0; prev < i; prev++){
                if(nums[prev] < nums[i]){
                    dp1[i] = Math.max(dp1[i], 1 + dp1[prev]);
                }
            }
        }

        for(int i = n - 1; i >= 0; i--){
            for(int prev = n - 1; prev > i; prev--){
                if(nums[prev] < nums[i]){
                    dp2[i] = Math.max(dp2[i], 1 + dp2[prev]);
                }
            }
        }

        int maxi = 0;
        for(int i = 0; i < dp1.length; i++){
            if(dp1[i] > 1 && dp2[i] > 1) maxi = Math.max(maxi, dp1[i] + dp2[i] - 1);
        }

        return n - maxi;
    }
}