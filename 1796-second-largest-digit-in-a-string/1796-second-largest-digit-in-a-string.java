class Solution {
    public int secondHighest(String s) {
        int first=-1;
        int second=-1;
        int i=0;
        while(i<s.length()){
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                int digit=ch-'0';
                if(digit>first){
                    second=first;
                    first=digit;
                }else if(digit>second && digit<first){
                    second=digit;
                }
            }
            i++;
        }
        return second;
    }
}