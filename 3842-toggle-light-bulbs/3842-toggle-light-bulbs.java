class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int arr[]=new int[101];
        for(int i=0;i<101;i++){
            arr[i]=0;
        }
        for(int i=0;i<bulbs.size();i++){
            int ele=bulbs.get(i);
            if(arr[ele]==1){
                arr[ele]=0;
            }else{
                arr[ele]=1;
            }
        }
        List<Integer> ll=new ArrayList<>();
        for(int i=0;i<101;i++){
            if(arr[i]==1){
                ll.add(i);
            }
        }
        Collections.sort(ll);
        return ll;
    }
}