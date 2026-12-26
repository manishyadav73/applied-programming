class Solution {
    public int pivotIndex(int[] nums) {
        int  n=nums.length;
        
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
       int leftSum=0;
       for(int i=0;i<n;i++){
        int rightsum=sum-(leftSum+nums[i]);
        if(leftSum==rightsum)return i;
        leftSum+=nums[i];
       }
       return -1;
    }
}