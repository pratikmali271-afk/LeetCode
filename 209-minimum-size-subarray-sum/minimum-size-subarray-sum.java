class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minLen = Integer.MAX_VALUE;
        int r = 0, l = 0, sum = 0;

        while(r < nums.length){
            sum += nums[r];
            while(sum >= target){
                int len = r - l + 1;
                minLen = Math.min(minLen, len);
                sum -= nums[l];
                l++;
            }
            r++;
        }
       return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}