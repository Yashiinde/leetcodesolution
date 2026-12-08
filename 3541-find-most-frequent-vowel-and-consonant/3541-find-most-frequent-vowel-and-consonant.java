class Solution {
    public int maxFreqSum(String s) {
        if(s.length()==0){
            return 0;
        }
        int freq[]=new int[101];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        int max1=0;
        int max2=0;
        // max1=max1=Math.max(freq[u-'0'],Math.max(freq[o-'0'],Math.max(freq[i-'0'],Math.max(freq[e-'0'],Math.max(freq[a-'0'],max1)))));
        for(int i=0;i<freq.length;i++){
            if(i==('a'-'a') || i==('e'-'a')|| i==('i'-'a')||i==('o'-'a')||i==('u'-'a')){
                max1=Math.max(freq[i],max1);
            }else {
                max2=Math.max(freq[i],max2);
            }
        }
     
        return max1+max2;
    }
}