class Solution {
    public boolean areNumbersAscending(String s) {
        ArrayList<Integer> l = new ArrayList<>();
        int sum = 0;
        for(char c:s.toCharArray()){
            if(c>='0' && c<='9'){
                sum=sum*10+(c-'0');
            }
            else{
                if(sum!=0){
                    l.add(sum);
                }
                sum=0;
            }
            
        }
        if(sum!=0){
            l.add(sum);
        }
        for(int i =0;i<l.size()-1;i++){
            if(l.get(i)>=l.get(i+1)){
                return false;
            }
        }
        return true;
    }
}