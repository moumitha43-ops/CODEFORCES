class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int l=nums.length;
        return (l%2==0)?l/2:(l+1)/2;
    }
}