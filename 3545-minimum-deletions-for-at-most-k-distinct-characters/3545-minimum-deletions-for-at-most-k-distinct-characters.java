class Solution {
    public int minDeletion(String s, int k) {
        int arr[]=new int[26];
        for(int i=0;i<26;i++){
            arr[i]=0;
        }
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'a']++;
        }
        int count=0;
        for(int i=0;i<26;i++){
            if(arr[i]!=0) count++;
        }
        if(k>=count) return 0;
        int naya[]=new int[count];
        int j=0;
        for(int i=0;i<26;i++){
            if(arr[i]!=0){
                naya[j]=arr[i];
                j++;
            }
        }
        Arrays.sort(naya);
        int ans=0;
        int i=0;
        while(k!=count){
            ans+=naya[i];
            i++;
            count--;
        }
        return ans;
    }
}