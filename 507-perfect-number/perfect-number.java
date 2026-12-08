class Solution {
    public boolean checkPerfectNumber(int num) {
        int sum = 0;

        for(int i = 1; i <= Math.sqrt(num); i++){
            if(num % i == 0){
                sum += i;
                if(num/i != i){
                    sum += num/i;
                }
            }
        }
        if(sum - num == num) return true;
        return false;
    }
}