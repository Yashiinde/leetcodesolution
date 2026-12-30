class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        int n=0;
        // Queue<String> q1=new LinkedList<>();
        for(String str:arr){
            if(map.get(str)==1){
                n++;
                if(n==k){
                    return str;
                }
            }
        }
        // if(q1.size()==0 || q1.size()<k){
            return "";
        // }
        // for(int i=0;i<k-1;i++){
        //     q1.poll();
        // }
        // return q1.poll();
        
    }
}