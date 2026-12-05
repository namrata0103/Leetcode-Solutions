class Solution {
    private int timer = 1;
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        int[] time = new int[n];
        int[] low = new int[n];
        boolean[] vis = new boolean[n];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0; i<connections.size(); i++){
            int u = connections.get(i).get(0);
            int v = connections.get(i).get(1);

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        List<List<Integer>> bridges = new ArrayList<>();
        for(int i=0; i<n; i++){
            if(!vis[i]){
                dfs(i, -1, adj, vis, time, low, bridges);
            }
        }
        return bridges;
    }
    public void dfs(int node, int parent, ArrayList<ArrayList<Integer>> adj, boolean[] vis, int[] time, int[] low, List<List<Integer>> bridges){
        vis[node] = true;
        time[node] = low[node] = timer;
        timer++;
        for(int neighbor: adj.get(node)){
            if(neighbor == parent) continue;
            if(!vis[neighbor]){
                dfs(neighbor, node, adj, vis, time, low, bridges);
                low[node] = Math.min(low[node], low[neighbor]);
                if(low[neighbor] > time[node]){
                    bridges.add(Arrays.asList(neighbor, node));
                }
            }
            else{
                low[node] = Math.min(low[node], time[neighbor]);
            }
        }
    }
}