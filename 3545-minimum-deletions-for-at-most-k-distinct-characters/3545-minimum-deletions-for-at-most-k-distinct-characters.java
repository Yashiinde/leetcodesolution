class Solution {
    public int minDeletion(String s, int k) {
        int arr[]=new int[27];
        int count=0;
        for(char  ch:s.toCharArray()){
            if(arr[ch-'a']==0){
                count++;
            }
            arr[ch-'a']++;
        }
        if(count<=k){
            return 0;
        }
        int tot=count-k;
        Arrays.sort(arr);
        int num1=0;
        int num2=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                continue;
            }
            if(num2==tot){
                break;
            }
            num1+=arr[i];
            num2++;
        }
        return num1;
    }
}