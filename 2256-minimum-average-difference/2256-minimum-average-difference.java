class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long pre[]=new long[n];
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            pre[i]=sum;
        }
        long minV=Integer.MAX_VALUE;
        int mini=0;
        for(int i=0;i<n-1;i++){
            long val1=pre[i]/(i+1);
            long val2=(sum-pre[i])/(n-i-1);
            long res=Math.abs(val1-val2);
            if(res<minV){
                minV=res;
                mini=i;
            }
        }
        long last=sum/n;
        if(last<minV){
            return n-1;
        }
        return mini;
    }
}