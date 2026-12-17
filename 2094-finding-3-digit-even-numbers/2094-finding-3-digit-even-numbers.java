class Solution {
    public int[] findEvenNumbers(int[] digits) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<digits.length;i++){
            if(digits[i]==0){
                continue;
            }
            
            for(int j=0;j<digits.length;j++){
                if(i==j){
                    continue;
                } 
                for(int k=0;k<digits.length;k++){
                    if(i==k || j==k){
                        continue;
                    }
                    if(digits[k]%2==0){
                        int num=digits[i]*100;
                        num+=digits[j]*10;
                        num+=digits[k];
                        set.add(num);
                    }
                }
            }
        }
        int size=set.size();
        int arr[]=new int[size];
        int i=0;
        for(int num:set){
            arr[i]=num;
            i++;
        }
        Arrays.sort(arr);
        return arr;
    }
}