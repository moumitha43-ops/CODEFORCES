class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> h = new TreeSet<>();
        for(char ch : s.toCharArray()){
            if(ch-'0'>=0 && ch-'0'<=9)
            h.add(ch-'0');
        }
        if(h.size()<=1)return -1;
        ArrayList<Integer> l = new ArrayList<>(h);

        return l.get(h.size()-2);
    }
}