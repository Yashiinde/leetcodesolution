class Solution {
    public String findValidPair(String s) {
        int arr[]=new int[10];
        StringBuilder str=new StringBuilder("");
        for(char ch:s.toCharArray()){
            arr[ch-'0']++;
        }
        for(int i=0;i<s.length()-1;i++){
            int first=s.charAt(i)-'0';
            int second=s.charAt(i+1)-'0';
            if(first!=second && arr[first]==first && arr[second]==second){
                return ""+s.charAt(i)+s.charAt(i+1);
            }
        }
        return str.toString();
    }
}