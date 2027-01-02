class Solution {
    public int secondHighest(String s) {
        int maxi=-1;
        int second=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int n=ch-'0';
                if(n>maxi){
                    second=maxi;
                    maxi=n;
                }else if(n<maxi && n>second){
                    second=n;
                }
            }
        }
        return second;
    }
}