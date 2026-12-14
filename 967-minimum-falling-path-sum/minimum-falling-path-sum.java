class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int[][] dp = new int[n][n];
        boolean[][] vis = new boolean[n][n];
        int mini = Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            mini = Math.min(mini, func(dp, n-1, i, matrix, vis));
        }
        return mini;
    }
    public static int func(int[][] dp, int i, int j, int[][] matrix, boolean[][] vis){
        if(j < 0 || j >= matrix.length) return (int)1e9;
        if(i == 0) return matrix[0][j];
        if(vis[i][j]) return dp[i][j];
        int up = func(dp, i-1, j, matrix, vis);
        int diagonalLeft = func(dp, i-1, j-1, matrix, vis);
        int diagonalRight = func(dp, i-1, j+1, matrix, vis);
        int mini = Math.min(diagonalLeft, diagonalRight);
        dp[i][j] = matrix[i][j] + Math.min(up, Math.min(diagonalLeft, diagonalRight));
        vis[i][j] = true;
        return dp[i][j];
    }
}