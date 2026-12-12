class Solution {
    public long maxProduct(int[] nums) {
        long min = Long.MAX_VALUE;
        int ind = 0;
        for(int i=0; i<nums.length; i++){
            if(Math.abs(nums[i]) < min){
                min = Math.abs(nums[i]);
                ind = i;
            }
        }
        nums[ind] = 100000;
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;
        long max3 = Long.MIN_VALUE;

        for(int i=0; i<nums.length; i++){
            int digit = Math.abs(nums[i]);
            if(digit > max1){
                max3 = max2;
                max2 = max1;
                max1 = digit;
            }
            else if(digit > max2){
                max3 = max2;
                max2 = digit;
            }
            else if(digit > max3){
                max3 = digit;
            }
        }
        return max1 * max2 * max3;
    }
}