class Solution {
    public int largestIsland(int[][] grid) {
        int n = grid.length;
        DisjointSet ds = new DisjointSet(n * n);
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, 1, -1};

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 0) continue;
                int node = i * n + j;
                for(int k=0; k<4; k++){
                    int nr = i + dr[k];
                    int nc = j + dc[k];
                    if(nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 1){
                        int neighbor = nr * n + nc;
                        ds.unionBySize(node, neighbor);
                    }
                }
            }
        }
        int ans = 0;
        boolean hasZero = false;
        for(int row=0; row<n; row++){
            for(int col=0; col<n; col++){
                if(grid[row][col] == 1) continue;
                hasZero = true;
                int cnt = 1;
                HashSet<Integer> set = new HashSet<>();

                for (int i = 0; i < 4; i++) {

                    int nr = row + dr[i];
                    int nc = col + dc[i];

                    if (nr >= 0 && nr < n &&
                        nc >= 0 && nc < n &&
                        grid[nr][nc] == 1) {

                        int parent = ds.findUPar(nr * n + nc);

                        if (set.add(parent)) {
                            cnt += ds.size[parent];
                        }
                    }
                }
                ans = Math.max(ans, cnt);
            }
        }
        if(!hasZero){
            return n * n;
        }
        return ans;
    }
    class DisjointSet{
        int[] parent;
        int[] size;

        DisjointSet(int n){
            parent = new int[n];
            size = new int[n];

            for(int i=0; i<n; i++){
                parent[i] = i;
                size[i] = 1;
            }
        }
        public int findUPar(int node){
            if(node == parent[node]){
                return node;
            }
            return parent[node] = findUPar(parent[node]);
        }
        public void unionBySize(int u, int v){
            int ulpU = findUPar(u);
            int ulpV = findUPar(v);
    
            if(ulpU == ulpV) return;
    
            if(size[ulpU] < size[ulpV]){
                parent[ulpU] = ulpV;
                size[ulpV] += size[ulpU]; 
            }
            else{
                parent[ulpV] = ulpU;
                size[ulpU] += size[ulpV];
            }
        }
    }
}