class Solution {
    char f(String s,int k){
        if(s.length()>k){
            return s.charAt(k-1);
        }
        StringBuilder sb = new StringBuilder();
        for(char ch:s.toCharArray()){
            sb.append(ch);
            if(ch=='z'){
                sb.append("a");
            }
            else{
                sb.append((char)(ch+1));
            }
        }
        System.out.println(sb.toString());
        
        return f(sb.toString(),k);
        
    }
    public char kthCharacter(int k) {
       return f("a",k);
    }
}