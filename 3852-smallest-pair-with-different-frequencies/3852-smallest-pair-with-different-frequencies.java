class Solution {
    public int[] minDistinctFreqPair(int[] nums) {
        int arr[]=new int[101];
        int arr1[]=new int[2];
        for(int num:nums){
            arr[num]++;
        }
        int num1=-1;
        int freq=0;
        int num2=-1;
        boolean x=true;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>freq && x){
                num1=i;
                freq=arr[i];
                x=false;
            }
            else if(arr[i]!=freq && arr[i]!=0){
                num2=i;
                break;
            }
        }
        if(num1==-1 || num2==-1){
           num1=-1;
           num2=-1;
        }
        arr1[0]=num1;
        arr1[1]=num2;
        return arr1;
    }
}