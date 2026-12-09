class Solution {
    public void checkPrimeFactors(int n, List<Integer> list) {
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                list.add(i);
            }
            while (n % i == 0) {
                n = n / i;
            }
        }
        if (n > 1) {
            list.add(n);
        }
    }
    public int distinctPrimeFactors(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            checkPrimeFactors(nums[i], list);
        }
        HashSet<Integer> set = new HashSet<>(list);

        return set.size();
    }
}
