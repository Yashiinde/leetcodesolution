class Solution {
    public int mostFrequentEven(int[] nums) {
        HashMap<Integer ,Integer> map=new HashMap<>();
        int even1=-1;
        for(int num:nums){
            if(num%2==0){
                map.put(num,map.getOrDefault(num,0)+1);
            }
        }
        if(map.size()==0){
            return -1;
        }
        int num1=-1;
        for(int key:map.keySet()){
            if(map.get(key)>even1){
                even1=map.get(key);
                num1=key;
            }
        }
        
        for(int key:map.keySet()){
            if(map.get(key)==even1){
               num1=Math.min(num1,key);
            }
        }
        return num1;
    }
}