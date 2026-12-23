class Solution {
    public ArrayList<Integer> bellmanFord(int V, int[][] edges, int src) {
        ArrayList<Integer> l = new ArrayList<>();
        int dist[] = new int[V];
        Arrays.fill(dist,(int)1e8);
        dist[src]=0;
        for(int i=0;i<V-1;i++){
            for(int[] edge:edges){
                int u=edge[0];
                int v=edge[1];
                int wt = edge[2];
                if(dist[u]!=(int)1e8 && dist[u]+wt<dist[v]){
                    dist[v]=dist[u]+wt;
                }
            }
        }
        ArrayList<Integer> list = new ArrayList<>();
        list.add(-1);
        for(int[] edge:edges){
                int u=edge[0];
                int v=edge[1];
                int wt = edge[2];
                if(dist[u]!=(int)1e8 && dist[u]+wt<dist[v]){
                    return  list;
                    
                }}
        
        for(int i:dist){
            l.add(i);
        }return l;
        
    }
}
