class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[][] dp = new int[n][n];
        for(int i=0; i<n; i++){
            Arrays.fill(dp[i], Integer.MAX_VALUE);
        }
        return func(0, 0, dp, triangle);
    }
    public static int func(int i, int j, int[][] dp, List<List<Integer>> triangle){
        if(i == triangle.size()-1) return triangle.get(i).get(j);
        if(dp[i][j] != Integer.MAX_VALUE) return dp[i][j];
        int d = triangle.get(i).get(j) + func(i+1, j, dp, triangle);
        int dg = triangle.get(i).get(j) + func(i+1, j+1, dp, triangle);
        return dp[i][j] = Math.min(d, dg);
    }
}