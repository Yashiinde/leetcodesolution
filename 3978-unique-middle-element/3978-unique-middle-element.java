class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int n=nums.length/2;
        int num=nums[n];
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==num){
                count++;
            }
        }
        if(count==1){
            return true;
        }
        return false;
    }
}