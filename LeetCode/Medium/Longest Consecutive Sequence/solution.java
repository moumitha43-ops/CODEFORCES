class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> s = new HashSet<>();
        for(int num:nums){
            s.add(num);
        }
        int maxi = 0;
        for(int num:s){
            if(!s.contains(num-1)){
                int curr=num;
                int cnt=1;

                while(s.contains(curr+1)){
                    cnt++;
                    curr++;
                }
                maxi=Math.max(maxi,cnt);
            }
        }return maxi;
    }
}