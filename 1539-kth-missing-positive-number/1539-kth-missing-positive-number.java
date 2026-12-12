class Solution {
    public int findKthPositive(int[] arr, int k) {
        int nums[]=new int[1001];
        for(int i=0;i<=1000;i++){
            nums[i]=-1;
        }
        for(int i=0;i<arr.length;i++){
            int j=arr[i];
            nums[j]=0;
        }
        int count=0;
        for(int i=1;i<=1000;i++){
            if(nums[i]==-1){
                count++;
            }
            if(count==k) return i;
        }
        return 1000+(k-count);
    }
}