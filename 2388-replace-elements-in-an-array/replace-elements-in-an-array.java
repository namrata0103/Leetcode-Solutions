class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(nums[i], i);
        }
        for(int[] it: operations){
            int oldValue = it[0];
            int newValue = it[1];
            int index = map.get(oldValue);
            map.remove(oldValue);
            map.put(newValue, index);

            nums[index] = newValue;
        }
        return nums;
    }
}