class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int n=nums.length;
        if(n<2)return  1;
        int left=1;
        int maxLen=0;
        for(int i=0;i<n-1;i++){
            if(nums[i]<nums[i+1]){
                left++;
            }else{
                
                left=1;
            }
            maxLen=Math.max(maxLen,left);
        }
        return maxLen;
    }
}