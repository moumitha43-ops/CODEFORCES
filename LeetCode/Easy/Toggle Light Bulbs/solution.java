class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> l = new ArrayList<>();
        for(int i:bulbs){
            if(l.contains(i)){
                l.remove(Integer.valueOf(i));
            }else{
                l.add(i);
            }
        }Collections.sort(l);
        return l;
    }
}