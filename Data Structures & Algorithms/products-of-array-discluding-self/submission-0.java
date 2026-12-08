class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prefix=1,sufix=1;
        int[] arr=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            arr[i]=prefix;
            prefix=prefix*nums[i];

        }
        for(int i=nums.length-1;i>=0;i--){
            arr[i]=arr[i]*sufix;
           sufix=sufix*nums[i];
        }
        return arr;
    }
}  
