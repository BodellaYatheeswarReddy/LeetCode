class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        char ans='|';
        for(int i=0;i<letters.length;i++){
            char c=letters[i];
            if(c>target && (c=='|' || c<ans)){
                ans=c;
            }
        }
        if(ans=='|') return letters[0];
        return ans;
    }
}