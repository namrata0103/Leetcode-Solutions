class Solution {
    public boolean isPalindrome(int x) {
        int num = x;
        int ans = 0;
        if(x < 0) return false;
        while(num > 0){
            int digit = num % 10;
            ans = (ans * 10) + digit;
            num = num / 10;
        }
        return ans == x;
    }
}