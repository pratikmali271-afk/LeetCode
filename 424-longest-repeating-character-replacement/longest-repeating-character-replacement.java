class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int[] hash = new int[26];
        int r = 0, l = 0, maxLen = 0, maxfreq = 0, changes = 0;

        while(r < n){
            hash[s.charAt(r) - 'A']++;
            maxfreq = Math.max(maxfreq, hash[s.charAt(r) - 'A']);
            changes = (r - l + 1) - maxfreq;
            while(changes > k){
                hash[s.charAt(l) - 'A']--;
                l++;
                changes = (r - l + 1) - maxfreq;
            }
            maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }
        return maxLen;
    }
}