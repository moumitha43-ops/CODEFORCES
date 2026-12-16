class Solution {
    int check(int[] nums,int mid){
        int sum = 0;
        for(int i:nums){
            sum+=Math.ceil((double)i/mid);
        }
        return sum;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int lo = 1;
        int hi = 0;
        int mid = 0;
        int ans = 0;
        for(int i:nums){
            hi=Math.max(hi,i);
        }
        while(lo<=hi){
            mid = (lo+hi)/2;
            if(check(nums,mid)<=threshold){
                ans = mid;
                hi = mid-1;
            }
            else{
                lo = mid+1;
            }
        }return ans;
    }
}