class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list=new ArrayList<>();
        int arr[]=new int[101];
        for(int i=0;i<bulbs.size();i++){
            int k=bulbs.get(i);
            if(arr[k]==-1){
                arr[k]=0;
            }else{
                arr[k]=-1;
            }
        }
        for(int i=1;i<arr.length;i++){
            if(arr[i]==-1){
                list.add(i);
            }
        }
        return list;
    }
}