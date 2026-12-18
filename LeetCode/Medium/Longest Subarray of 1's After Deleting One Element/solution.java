class Solution {
    public int longestSubarray(int[] nums) {
        int lo =0;
        int zero = 0;
        int l = 0;
        for(int hi = 0;hi<nums.length;hi++){
            if(nums[hi]==0){
                zero++;
            }
            while(zero>1){
                if(nums[lo]==0){
                    zero--;
                }
                lo++;
            }
            l=Math.max(hi-lo+1,l);
        }
        return l-1;
    }
}