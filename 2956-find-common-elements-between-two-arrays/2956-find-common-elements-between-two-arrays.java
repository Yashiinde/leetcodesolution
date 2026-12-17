class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
       HashSet<Integer> set1=new HashSet<>();
       HashSet<Integer> set2=new HashSet<>();
       int arr[]=new int[2];
       for(int i=0;i<nums1.length;i++){
        set1.add(nums1[i]);
       } 
       
       for(int j=0;j<nums2.length;j++){
        set2.add(nums2[j]);
       }
       int c1=0;
       int c2=0;
       for(int num:nums1){
        if(set2.contains(num)){
            c1++;
        }
       }
       for(int num:nums2){
        if(set1.contains(num)){
            c2++;
        }
       }
       arr[0]=c1;
       arr[1]=c2;
       return arr;
    }
}