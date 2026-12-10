class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> pos=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            pos.put(nums[i],i);
        }
        for(int arr[]:operations){
            int idx=pos.get(arr[0]);
            nums[idx]=arr[1];
            pos.put(nums[idx],idx);
        }
        return nums;
    }
}