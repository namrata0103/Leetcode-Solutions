class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for(int i=0; i<n; i++){
            Arrays.fill(dp[i], Integer.MIN_VALUE);
        }
        return func(0, prices, dp, n, 1);
    }
    public static int func(int i, int[] prices, int[][] dp, int n, int buy){
        if(i == n) return 0;
        if(dp[i][buy] != Integer.MIN_VALUE){
            return dp[i][buy];
        }
        int profit = 0;
        if(buy == 1){
            int take = -prices[i] + func(i+1, prices, dp, n, 0);
            int notTake = 0 + func(i+1, prices, dp, n, 1);
            profit = Math.max(take, notTake);
        }
        else{
            int sell = prices[i] + func(i+1, prices, dp, n, 1);
            int notSell = 0 + func(i+1, prices, dp, n, 0);
            profit = Math.max(sell, notSell);
        }
        return dp[i][buy] = profit;
    }
}