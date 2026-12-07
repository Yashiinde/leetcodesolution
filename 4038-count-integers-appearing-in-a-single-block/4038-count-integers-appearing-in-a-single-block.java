class Solution {
    public int countSpecialIntegers(int[] nums) {
        int arr[]=new int[101];
        int prev=0;
        int count=0;
        if(nums.length==1){
            return 1;
        }
        for(int num:nums){
            if(arr[num]==-1){
                prev=num;
                continue;
            }
            if(arr[num]!=0 && num!=prev){
                arr[num]=-1;
            }
             else if(arr[num]==0 || num==prev){ 
                arr[num]++;
            }
            prev=num;
        }
       for(int num:arr){
        if(num>0){
            count++;
        }
        
       }
       return count;
    }
}