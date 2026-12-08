class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int s=1,e=numbers.length;
        while(s<e){
            int sum=numbers[s-1]+numbers[e-1];
            if(sum==target){
                return new int[]{s,e};
            }
            else if(sum<target) s++;
            else e--;
        }
        return new int[]{};
    }
}
