class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        HashSet<Integer> set1=new HashSet<>();
        HashSet<Integer> set2=new HashSet<>();
        List<Integer> list=new ArrayList<>();
        for(int num:nums1){
            set1.add(num);
        }
        for(int num:nums2){
            if(set1.contains(num)){
                set2.add(num);
            }
        }
        for(int num:nums3){
            if(set1.contains(num)){
                set2.add(num);
            }
        }
        set1.clear();
        for(int num:nums2){
            set1.add(num);
        }
        for(int num:nums3){
            if(set1.contains(num)){
                set2.add(num);
            }
        }

        for(int key:set2){
            list.add(key);
        }
        return list;
    }
}