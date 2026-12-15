class Solution {
    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][][] dp = new int[n][m][m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        return func(0, 0, m-1, dp, grid);
    }
    public static int func(int i, int j1, int j2, int[][][] dp, int[][] grid){
        int n = grid.length;
        int m = grid[0].length;
        if(j1 < 0 || j1 >= m || j2 < 0 || j2 >= m) return (int)(-1e8);
        if(dp[i][j1][j2] != -1) return dp[i][j1][j2];
        if(i == n-1){
            if(j1 != j2){
                return grid[i][j1] + grid[i][j2];
            }
            else{
                return grid[i][j1];
            }
        }
        int maxi = Integer.MIN_VALUE;
        for(int l=-1; l<=1; l++){
            for(int r=-1; r<=1; r++){
                if(j1 == j2){
                    maxi = Math.max(maxi, grid[i][j1]+func(i+1, j1+l, j2+r, dp, grid));
                }
                else{
                    maxi = Math.max(maxi, grid[i][j1]+grid[i][j2]+func(i+1, j1+l, j2+r, dp, grid));
                }
            }
        }
        dp[i][j1][j2] = maxi;
        return dp[i][j1][j2];
    }
}