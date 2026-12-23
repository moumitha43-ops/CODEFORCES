class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int V = adj.size();
        int[] vis = new int[V];
        PriorityQueue<int []> pq = new PriorityQueue<>(
            (a,b)->a[1]-b[1]    
        ); 
        int sum=0;
        pq.offer(new int[]{0,0});
        vis[0]=1;
        while(pq.size()>0){
            int u=pq.peek()[0];
            int wt=pq.peek()[1];
            pq.poll();
            if(vis[u]==0){
                vis[u]=1;
                sum+=wt;
            }
            for(ArrayList<Integer> edge : adj.get(u)){
                int v = edge.get(0);
                int edW = edge.get(1);
                if(vis[v]==0){
                    pq.offer(new int[]{v,edW});
                }
            }
        }return sum;
        
    }
}