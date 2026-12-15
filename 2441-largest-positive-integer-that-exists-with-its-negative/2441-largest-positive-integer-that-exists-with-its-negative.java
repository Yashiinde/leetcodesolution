class Solution {
    public int findMaxK(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int num=-1;
        for(int i=0;i<nums.length;i++){
            int num1=nums[i];
            if(num1<0){
                num1=num1*(-1);
                if(set.contains(num1) && num1>num){
                    num=num1;
                }
            }else{
                  num1=num1*(-1);
                  if(set.contains(num1) && num1>num){
                    num=num1;
                }
            }
        }
        return num;
    }
}