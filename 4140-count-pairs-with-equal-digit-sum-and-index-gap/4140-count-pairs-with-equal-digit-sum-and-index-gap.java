class Solution {
    public long countPairs(int[] nums, int d) {
        int n=nums.length;
        if(n==1) return 0;
        for(int i=0;i<n;i++){
            int num=nums[i];
            int sum=0;
            while(num>0){
                sum+=(num%10);
                num/=10;
            }
            nums[i]=sum;
        }
        long ans=0;
        Map<Integer,List<Integer>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i],new ArrayList<>());
                map.get(nums[i]).add(i);
            }else{
                List<Integer> l=map.get(nums[i]);
                int len=l.size();
                int idx=binarySearch(l,len,i-d);
                ans+=(idx+1);
                map.get(nums[i]).add(i);
            }
        }
        return ans;
    }
    public int binarySearch(List<Integer> l,int n,int k){
        int low=0,high=n-1;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            int idx=l.get(mid);
            if(k>=idx){
                ans=mid;
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans;
    }
}