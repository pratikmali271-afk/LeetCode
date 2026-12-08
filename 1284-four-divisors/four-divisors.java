class Solution {
    public int sumFourDivisors(int[] nums) {
        int total = 0;
        for (int n : nums) {
            int count = 0;
            int sum = 0;

            for (int i = 1; i * i <= n; i++) {
                if (n % i == 0) {
                    count++;
                    sum += i;

                    // Pair divisor
                    if (i != n / i) {
                        count++;
                        sum += n / i;
                    }
                }

                // No need to continue if more than 4 divisors
                if (count > 4) {
                    break;
                }
            }
            if (count == 4) {
                total += sum;
            }
        }
        return total;
    }
}
