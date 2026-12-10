class Solution {
    int[] prime;
    public void countPrimes(int n) {
        prime = new int[n + 1];

        if (n < 2) return;
        
        Arrays.fill(prime, 1);
        prime[0] = prime[1] = 0;

        for(int i = 2; i*i <= n; i++){
            if(prime[i] == 1){
                for(int j = i*i; j <= n; j += i){
                    prime[j] = 0;
                }
            }
        }
    }
    public int[] closestPrimes(int left, int right) {
        countPrimes(right);

        int num1 = -1;
        int num2 = -1;
        int prev = -1;
        int mini = Integer.MAX_VALUE;

        for (int i = left; i <= right; i++) {
            if (prime[i] == 1) {
                if (prev != -1) {
                    int diff = i - prev;
                    if (diff < mini) {
                        mini = diff;
                        num1 = prev;
                        num2 = i;
                    }
                    if (mini == 1) break;
                }
                prev = i;
            }
        }
        return new int[]{num1, num2};
    }
}