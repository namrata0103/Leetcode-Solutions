class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dp = new int[n][m];
        for(int i=0; i<n; i++){
            Arrays.fill(dp[i], -1);
        }
        return func(n-1, m-1, dp, grid);
    }
    public static int func(int i, int j, int[][] dp, int[][] grid){
        if(i == 0 && j == 0) return grid[i][j];
        if(i == 0){
            return dp[i][j] = grid[i][j] + func(i, j-1, dp, grid);
        }
        if(j == 0){
            return dp[i][j] = grid[i][j] + func(i-1, j, dp, grid);
        }
        if(dp[i][j] != -1) return dp[i][j];
        int up = grid[i][j] + func(i-1, j, dp, grid);
        int left = grid[i][j] + func(i, j-1, dp, grid);
        return dp[i][j] = Math.min(up, left);
    }
}