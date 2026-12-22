class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;
        int sum = 0;
        for(int i=0; i<n; i++){
            sum += stones[i];
        }
        int target = sum / 2;
        int[][] dp = new int[n][target+1];
        for(int i=0; i<n; i++){
            Arrays.fill(dp[i], -1);
        }
        int best = func(n-1, target, dp, stones, n);
        return sum - (2 * best);
    }
    public static int func(int i, int target, int[][] dp, int[] stones, int n){
        if(i == 0){
            if(stones[0] <= target){
                return stones[0];
            }
            return 0;
        }
        if(dp[i][target] != -1) return dp[i][target];
        int notTake = func(i-1, target, dp, stones, n);
        int take = 0;
        if(stones[i] <= target){
            take = stones[i] + func(i-1, target-stones[i], dp, stones, n);
        }
        return dp[i][target] = Math.max(take, notTake);
    }
}