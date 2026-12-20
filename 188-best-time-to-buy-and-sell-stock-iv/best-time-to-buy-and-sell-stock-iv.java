class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n][2][k+1];
        for(int i=0; i<n; i++){
            for(int j=0; j<2; j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        return func(0, 1, k, dp, prices);
    }
    public static int func(int i, int buy, int cap, int[][][] dp, int[] prices){
        int n = prices.length;
        if(cap == 0) return 0;
        if(i == n) return 0;
        if(dp[i][buy][cap] != -1) return dp[i][buy][cap];
        int profit = 0;
        if(buy == 1){
            int take = -prices[i] + func(i+1, 0, cap, dp, prices);
            int notTake = func(i+1, 1, cap, dp, prices);
            profit = Math.max(take, notTake);
        }
        else{
            int sell = prices[i] + func(i+1, 1, cap-1, dp, prices);
            int notSell = func(i+1, 0, cap, dp, prices);
            profit = Math.max(sell, notSell);
        }
        return dp[i][buy][cap] = profit;
    }
}