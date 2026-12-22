class Solution {
    public boolean canPartition(int[] nums) {
       int n = nums.length;
       int sum = 0;
       for(int i=0; i<n; i++){
        sum += nums[i];
       }
       if(sum % 2 != 0) return false;
       int target = sum / 2;
       Boolean[][] dp = new Boolean[n][target+1];
       return func(n-1, target, dp, nums, n);
    }
    public static boolean func(int i, int target, Boolean[][] dp, int[] nums, int n){
        if(target == 0) return true;
        if(i == 0) return (nums[0] == target);
        if(dp[i][target] != null) return dp[i][target];
        boolean notTake = func(i-1, target, dp, nums, n);
        boolean take = false;
        if(target >= nums[i]){
            take = func(i-1, target-nums[i], dp, nums, n);
        }
        return dp[i][target] = (take) || (notTake);
    }
}