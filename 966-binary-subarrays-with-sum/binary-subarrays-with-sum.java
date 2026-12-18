class Solution {
        public int f(int[] nums, int goal) {
        if(goal < 0) return 0;

        int r = 0, l = 0, sum = 0, subArray = 0;
        while(r < nums.length){
            sum += nums[r];
            while(sum > goal){
                sum -= nums[l];
                l++;
            }
            subArray += (r - l + 1);
            
            r++;
        }
        return subArray;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        if(goal < 0) return 0;
        return f(nums, goal) - f(nums, goal - 1);
    }
}