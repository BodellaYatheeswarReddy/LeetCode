class Solution {
    public boolean squareIsWhite(String coordinates) {
        int count=2;
        char arr[]=coordinates.toCharArray();
        String s=arr[1]+"";
        int a=Integer.parseInt(s);
        if(arr[0]=='a' || arr[0]=='c' || arr[0]=='e' || arr[0]=='g'){
            if(a%count==1){
                return false;
            }
            return true;
                                
        }
        if(a%count==1)return true;
        return false;
    }
}