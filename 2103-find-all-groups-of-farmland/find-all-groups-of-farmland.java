class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        List<int[]> ans = new ArrayList<>();
        boolean[][] vis = new boolean[n][m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                int[] bond = {i, j};
                if(land[i][j] == 1 && !vis[i][j]){
                    dfs(land, i, j, bond, vis, n, m);
                    ans.add(new int[]{i, j, bond[0], bond[1]});
                }
            }
        }
        return ans.toArray(new int[ans.size()][4]);
    }
    public static void dfs(int[][] land, int row, int col, int[] bond, boolean[][] vis, int n, int m){
        vis[row][col] = true;
        bond[0] = Math.max(bond[0], row);
        bond[1] = Math.max(bond[1], col);
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for(int i=0; i<4; i++){
            int nr = row + dr[i];
            int nc = col + dc[i];
            if(nr >= 0 && nr < n && nc >= 0 && nc < m && land[nr][nc] ==1 && vis[nr][nc] == false){
                dfs(land, nr, nc, bond, vis, n, m);
            }
        }
    }
}