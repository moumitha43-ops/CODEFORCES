class Solution {
    int rec(String s,int i,int j){
        int l = j-i+1;
        while(i<=j){
            if(s.charAt(i)!=s.charAt(j)){
                return -1;
            }
            i++;
            j--;
        }
        return l;
    }
    public String longestPalindrome(String s) {
        int lo = 0;
        int hi = s.length()-1;
        int maxi = Integer.MIN_VALUE;
        Stack<String> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            for(int j=0;j<s.length();j++){
                if(rec(s,i,j)>maxi){
                    maxi=rec(s,i,j);
                    st.push(s.substring(i,j+1));
                }
            }
        }return st.pop();
    }
}