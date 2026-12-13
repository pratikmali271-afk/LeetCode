class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();

        int maxLen = 0;
        int l = 0;
        int r = 0;

        int[] hash = new int[256];
        Arrays.fill(hash, -1);

        while(r < n){
            if(hash[s.charAt(r)] != -1){
                if(hash[s.charAt(r)] >= l) l = hash[s.charAt(r)] + 1;
            }

            int len = r - l + 1;
            maxLen = Math.max(len, maxLen);
            hash[s.charAt(r)] = r;
            r++;
        }
        return maxLen;
    }
}