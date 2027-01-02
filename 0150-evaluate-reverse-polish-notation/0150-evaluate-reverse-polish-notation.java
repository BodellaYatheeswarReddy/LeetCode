class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String s=tokens[i];
            if(s.equals("+")){
                int a=st.pop();
                int b=st.pop();
                st.push(a+b);
            }else if(s.equals("-")){
                int a=st.pop();
                int b=st.pop();
                st.push(b-a);
            }else if(s.equals("*")){
                int a=st.pop();
                int b=st.pop();
                st.push(a*b);
            }else if(s.equals("/")){
                int a=st.pop();
                int b=st.pop();
                st.push(b/a);
            }else{
                int n=Integer.parseInt(s);
                st.push(n);
            }
        }
        return st.pop();
    }
}