class Solution {
    public  boolean isPrime(int n){
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++){
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
     public boolean checkPrimeFrequency(int[] nums){
        int arr[]=new int[101];
        for(int num:nums){
            arr[num]++;
        }
        for(int num:arr){
            if(isPrime(num)){
                return true;
            }
        }
        return false;
    }
}