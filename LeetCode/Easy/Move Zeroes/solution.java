class Solution {
    public void moveZeroes(int[] nums) {
        int e=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                nums[e++]=nums[i];
            }
        }
        for(int i=e;i<nums.length;i++){
            nums[i] = 0;
        }
    }
}