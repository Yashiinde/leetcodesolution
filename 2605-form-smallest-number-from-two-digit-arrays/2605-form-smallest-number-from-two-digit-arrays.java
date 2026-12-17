class Solution {
    public int minNumber(int[] nums1, int[] nums2) {
        HashSet<Integer> set=new HashSet<>();
        int s1=11;
        for(int num:nums1){
            set.add(num);
            if(num<s1){
                s1=num;
            }
        }
        int s2=11;
        int num1=10;
        for(int num:nums2){
            if(set.contains(num) && num<num1){
                num1=num;
            }
            if(s2>num){
                s2=num;
            }
        }
        if(num1<10){
            return num1;
        }
        if(s2<s1){
            num1=s2*10;
            num1+=s1;
        }else{
            num1=s1*10;
            num1+=s2;
        }
        return num1;
    }
}