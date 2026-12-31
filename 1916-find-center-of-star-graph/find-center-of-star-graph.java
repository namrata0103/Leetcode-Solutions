class Solution {
    public int findCenter(int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        int n = edges.length+1;
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int ans = 0;
        int size = 0;
        for(int i=0; i<adj.size(); i++){
            if(adj.get(i).size() > size){
                size = adj.get(i).size();
                ans = i;
            }
        }
        return ans;
    }
}