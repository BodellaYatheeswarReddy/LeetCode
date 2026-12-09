class WordDictionary {
    class Node{
        Node children[]=new Node[26];
        boolean eow;
        Node(){
            for(int i=0;i<children.length;i++){
                children[i]=null;
            }
        }
    }
    Node root;
    public WordDictionary() {
        root=new Node();
    }
    
    public void addWord(String word) {
        Node cur=root;
        for(int i=0;i<word.length();i++){
            int idx=word.charAt(i)-'a';
            if(cur.children[idx]==null){
                cur.children[idx]=new Node();
            }
            cur=cur.children[idx];
        }
        cur.eow=true;
    }
    
    public boolean search(String word) {
        return helper(root,word,0);
    }
    public boolean helper(Node cur,String word,int i){
        if(i==word.length()) return cur.eow;
        char ch=word.charAt(i);
        if(ch=='.'){
            for(int j=0;j<26;j++){
                if(cur.children[j]!=null){
                    if(helper(cur.children[j],word,i+1)){
                        return true;
                    }
                }
            }
            return false;
        }
        int idx=ch-'a';
        if(cur.children[idx]==null)  return false;
        return helper(cur.children[idx],word,i+1);
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */