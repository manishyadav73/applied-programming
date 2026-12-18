class Solution {
    public void moveZeroes(int[] nums) {
        int pos=0;
        int n=nums.length;
        for(int num:nums){
            if(num!=0){
                nums[pos]=num;
                pos++;
            }
        }
        while(pos<n){
            nums[pos]=0;
            pos++;
        }
    }
}