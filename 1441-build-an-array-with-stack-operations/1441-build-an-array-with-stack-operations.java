class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> ll=new ArrayList<>();
        int j=0;
        for(int i=1;i<=n && j<target.length;i++){
            ll.add("Push");
            if(i==target[j]){
                j++;
            }else{
                ll.add("Pop");
            }
        }
        return ll;
    }
}