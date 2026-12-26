class Solution {
    public int countSubarrays(int[] nums) {
        Set<Integer> set=new HashSet<>();
        int ans=0;
        for(int i:nums){
            if(set.contains(i)) ans++;
            set.add(i);
        }
        return ans;
    }
}