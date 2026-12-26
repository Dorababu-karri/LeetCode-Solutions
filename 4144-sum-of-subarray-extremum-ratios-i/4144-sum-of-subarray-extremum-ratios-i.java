class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans=0.0;
        
            int n=nums.length;
            for(int i=0;i<n;i++){
                int mx=0,min=101;
                for(int j=i;j<n;j++){
                    mx=Math.max(nums[j],mx);
                    min=Math.min(nums[j],min);
                    double sum=mx/(min*1.0);
                    ans+=sum;
                }
            }
        
        return ans;
    }
}