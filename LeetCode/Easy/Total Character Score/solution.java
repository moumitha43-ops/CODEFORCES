class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int sum=0;
        for(int i=0;i<chars.length();i++){
            int cnt=0;
            int mini = Integer.MAX_VALUE;
            for(char ch : word.toCharArray()){
                if(ch==chars.charAt(i)){
                    cnt++;
                }
            }
            mini = Math.min(cnt,limits[i]);
            sum+=mini;
        }return sum;
    }
}