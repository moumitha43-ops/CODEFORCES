class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(String st:words){
            sb.append(st);
            if(s.equals(sb.toString()))return true;
            if(sb.length()>s.length())return false;;
        }
        return false;
    }
}