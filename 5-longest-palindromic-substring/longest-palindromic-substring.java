class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        int maxL = Integer.MIN_VALUE;
        String ans = "";
        for(int i=0; i<n; i++){
            //StringBuilder sb = new StringBuilder();
            for(int j=i; j<n; j++){
                String sb = s.substring(i, j+1);
                if(isPalindrome(sb)){
                    if(sb.length() > maxL){
                        maxL = sb.length();
                        ans = sb;
                    }
                }
            }
        }
        return ans;
    }
    public static boolean isPalindrome(String s){
        int start = 0;
        int end = s.length() - 1;
        while(start <= end){
            if(s.charAt(start) != s.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}