class Solution {
    public List<Integer> Solve(int[] nums){
        int n = nums.length;

        int[] dp = new int[n];
        int[] hash = new int[n];
        Arrays.fill(dp, 1);

        int maxi = 1;
        int lastIdx = 0;
        for(int idx = 0; idx < n; idx++){
            hash[idx] = idx;
            for(int prev = 0; prev < idx; prev++){
                if(nums[idx]%nums[prev] == 0 && 1 + dp[prev] > dp[idx]){
                    dp[idx] = 1 + dp[prev];
                    hash[idx] = prev;
                }
            }
            if(dp[idx] > maxi){
                maxi = dp[idx];
                lastIdx = idx;
            }
        }
        List<Integer> ans = new ArrayList<>();
        ans.add(nums[lastIdx]);
        // int i = 1;
        while(hash[lastIdx] != lastIdx){
            lastIdx = hash[lastIdx];
            ans.add(nums[lastIdx]); // 16 11 5
            // i++;
        }
        return ans;
    }
    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);
        return Solve(nums);
    }
}