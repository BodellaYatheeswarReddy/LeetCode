class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='0' || ch=='1' ||ch=='2' ||ch=='3' ||ch=='4' ||ch=='5' ||ch=='6' ||ch=='7' ||ch=='8' ||ch=='9' ){
                sb.append((char)(ch-'0'+s.charAt(i-1)));
            }else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}