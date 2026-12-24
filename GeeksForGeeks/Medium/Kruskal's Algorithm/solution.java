class Solution {
    static int findParent(int node,int parent[]){
        if(parent[node]==node)return node;
        return parent[node]=findParent(parent[node],parent);
    }
    static void union(int u,int v,int parent[],int rank[]){
        int pu = findParent(u,parent);
        int pv = findParent(v,parent);
        if(pu==pv)return ;
        if(rank[pu]<rank[pv]){
            parent[pu]=pv;
        }
        else if(rank[pv]<rank[pu]){
            parent[pv]=pu;
        }
        else{
            parent[pv]=pu;
            rank[pu]++;
        }
    }
    static int kruskalsMST(int V, int[][] edges) {
        // code here
        int parent[]=new int[V];
        int rank[]=new int[V];
        for(int i=0;i<V;i++)parent[i]=i;
        int sum=0;
        Arrays.sort(edges, (a,b)->a[2]-b[2]);
        for(int []edge:edges){
            int pu = findParent(edge[0],parent);
            int pv = findParent(edge[1],parent);
            int wt = edge[2];
            if(pu!=pv){
                union(pu,pv,parent,rank);
                sum+=wt;
            }
        }return sum;
    }
}
