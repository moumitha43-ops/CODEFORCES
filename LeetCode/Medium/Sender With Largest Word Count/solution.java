class Solution {
    public String largestWordCount(String[] messages, String[] senders) {
        HashMap<String,Integer> mp =new HashMap<>();
        int index = 0;
        int max_cnt = 0;
        String ss=" ";
        for(String s : messages){
            int cnt  = (s.trim().split("\\s+")).length;
            mp.put(senders[index],mp.getOrDefault(senders[index],0)+cnt);
            if(mp.get(senders[index])>max_cnt){
                max_cnt=mp.get(senders[index]);
                ss = senders[index];
            }
            else if(mp.get(senders[index])==max_cnt){
                if(ss.compareTo(senders[index])<0)
                ss = senders[index];
            }
            index++;
        }System.out.println(mp);
        return ss;
    }
}