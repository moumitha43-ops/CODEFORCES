class Solution {
    int check(int[] nums,int mid){
        int sum = 0;
        for(int i:nums)
        sum += Math.ceil((double)i/mid);
        return sum;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int lo = 0;
        int hi = 0;
        int mid = 0;
        int ans = 0;
        for(int i:piles){
            hi = Math.max(hi,i);
        }
        while(lo<=hi){
            mid = (lo+hi) / 2;
            if(check(piles,mid)<=h){
                ans = mid;
                hi = mid-1;
            }
            else{
                lo = mid + 1;
            }
        }return ans;
    }
}