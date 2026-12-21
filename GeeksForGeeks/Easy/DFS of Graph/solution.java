class Solution {
    public void dfs1(int node,int[] vis,ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> ans){
        vis[node] = 1;
        ans.add(node);
        for(int neighbour : adj.get(node)){
            if(vis[neighbour]==0){
                dfs1(neighbour,vis,adj,ans);
            }
        }
    }
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] vis = new int[n];
        ArrayList<Integer> ans = new ArrayList<>();
        dfs1(0,vis,adj,ans);
        return ans;

    }
}