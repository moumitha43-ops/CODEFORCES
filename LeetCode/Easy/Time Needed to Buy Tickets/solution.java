class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int cnt=0;
        while(tickets[k]>0){
        for(int i=0;i<tickets.length;i++){
            if(tickets[i]==0){
                continue;
            }
            tickets[i]--;
            cnt++;
            if(tickets[k]==0){
                return cnt;
            }
        }
        for(int i=0;i<tickets.length;i++){
            System.out.print(tickets[i]+" ");
        }System.out.println("-"+cnt);
        }
        return cnt;
    }
}