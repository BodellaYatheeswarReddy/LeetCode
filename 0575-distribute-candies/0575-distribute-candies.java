class Solution {
    public int distributeCandies(int[] candyType) {
        Set<Integer> set=new HashSet<>();
        int count=0;
        for(int i=0;i<candyType.length;i++){
            if(!set.contains(candyType[i])){
                count++;
                set.add(candyType[i]);
            }
        }
        int n=candyType.length/2;
        if(n>count) return count;
        return n;
    }
}