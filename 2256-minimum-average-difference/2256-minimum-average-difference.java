class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long pre[]=new long[n+1];
        for(int i=1;i<=n;i++)
            pre[i]=pre[i-1]+nums[i-1];
        long ans=Long.MAX_VALUE;
        int idx=0;
        for(int i=0;i<n;i++){
            long first=pre[i+1]/(i+1);
            long last=0;
            if(i!=n-1)
            last=(pre[n]-pre[i+1])/(n-i-1);
            long val=Math.abs(first-last);
            System.out.println(val);
            if(val<ans){
                idx=i;
                ans=val;
            }
        }
        return idx;

    }
}