class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer,Integer>  map=new HashMap<>();
        int ans1=0,ans2=0;
        for(int i=0;i<nums.length;i++){
            int diff=target-nums[i];
            if(map.containsKey(diff)){
             ans1=map.get(diff);
             ans2=i;
            }
            map.put(nums[i],i);
        }
        return new int[]{ans1,ans2};
    }
}
