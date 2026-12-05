class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        char c=s.charAt(0);
        st.push(c);
        for(int i=1;i<s.length();i++){
            char ch=s.charAt(i);
            if(!st.isEmpty()){
                char temp=st.peek();
                if(Math.abs(temp-ch)==1 || Math.abs(temp-ch)==25){
                    st.pop();
                    continue;
                }
            }
            st.push(ch);
            
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            char te=st.pop();
            sb.append(te);
        }
        return sb.reverse().toString();
    }
}