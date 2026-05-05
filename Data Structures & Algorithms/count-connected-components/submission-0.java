class Solution {
    public int countComponents(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        boolean visited[] = new boolean[n];
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int edge[]:edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int count =0;
        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(i,visited,adj);
                count++;
            }
        }
        return count;
    }
    public void dfs(int node,boolean visited[],ArrayList<ArrayList<Integer>> adj ){
        visited[node]=true;
        for(int neighbour : adj.get(node)){
            if(!visited[neighbour]){
                dfs(neighbour,visited,adj);
            }
        }
    }
}
