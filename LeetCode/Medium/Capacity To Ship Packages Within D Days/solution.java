class Solution {
    boolean check(int nums[], int days,int mid){
        int sum = 0, cnt = 1;
        for(int i:nums){
            sum+=i;
            if(sum>mid){
                sum=i;
                cnt++;
            }
        }
        if(cnt<=days)return true;
        return false;
    }
    public int shipWithinDays(int[] weights, int days) {
        int lo=0,hi=0,mid=0,ans=0;
        int sum=0;
        for(int i:weights){
            lo = Math.max(lo,i);
            hi+=i;
        }
        
        while(lo<=hi){
            mid = (lo+hi) / 2;
            if(check(weights,days,mid)){
                ans = mid;
                hi=mid-1;
            }
            else{
                lo = mid+1;
            }
        }return ans;
    }
}