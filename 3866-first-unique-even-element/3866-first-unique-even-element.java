class Solution {
    public int firstUniqueEven(int[] nums) {
       int arr[]=new int[101];
       for(int num:nums){
        arr[num]++;
       }
       int n=-1;
       for(int num:nums){
        int num1=arr[num];
        if(num%2==0 && num1==1){
            n=num;
            break;
        }
       }
       return n; 
    }
}