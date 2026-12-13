class Solution {
    public void dfs(int i,boolean[] vis,List<List<Integer>> adj) {
        vis[i] = true;
        for(var it : adj.get(i)){
            if(!vis[it]){
                dfs(it,vis,adj);
            }
        }
    }
    public int countComponents(int n, int[][] edges) {
        int cnt = 0;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        for(var it : edges){
            int u = it[0], v = it[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] vis = new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(i,vis,adj);
                cnt++;
            }
        }
        return cnt;
    }
}
