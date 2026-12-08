class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long arr[]=new long[n];
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            arr[i]=sum;
        }
        long mini=Long.MAX_VALUE;
        int j=1;
        int ans=0;
        for(int i=0;i<n;i++){
            long left=arr[i]/j;
            long right=0;
            if(i!=n-1){
                right=(arr[n-1]-arr[i])/(n-j);
            }
            long avg=Math.abs(left-right);
            if(avg<mini){
                ans=i;
                mini=avg;
            }
            j++;
        }
        return ans;
    }
}