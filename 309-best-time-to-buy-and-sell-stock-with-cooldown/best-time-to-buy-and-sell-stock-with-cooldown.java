class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for(int i=0; i<n; i++){
            Arrays.fill(dp[i], -1);
        }
        return func(0, 1, dp, prices, n);
    }
    public static int func(int i, int buy, int[][] dp, int[] prices, int n){
        if(i >= n) return 0;
        if(dp[i][buy] != -1) return dp[i][buy];
        int profit = 0;
        if(buy == 1){
            int take = -prices[i] + func(i+1, 0, dp, prices, n);
            int notTake = func(i+1, 1, dp, prices, n);
            profit = Math.max(take, notTake);
        }
        else{
            int sell = prices[i] + func(i+2, 1, dp, prices, n);
            int notSell = func(i+1, 0, dp, prices, n);
            profit = Math.max(sell, notSell);
        }
        return dp[i][buy] = profit;
    }
}