class Solution {
    public int minSwaps(String s) {
        int cnt1 = 0;
        int cnt0 = 0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) - '0' == 0) cnt0++;
            if(s.charAt(i) - '0' == 1) cnt1++;
        }
        if(Math.abs(cnt1 - cnt0) > 1){
            return -1;
        }
        int swaps = Integer.MAX_VALUE;
        if(cnt1 >= cnt0){
            int mismatch = 0;
            for(int i=0; i<s.length(); i++){
                char expected = '0';
                if(i % 2 == 0){
                    expected = '1';
                }
                else{
                    expected = '0';
                }
                if(s.charAt(i) != expected){
                    mismatch++;
                }
            }
            swaps = Math.min(mismatch/2, swaps);
        }
        if(cnt0 >= cnt1){
            int mismatch = 0;
            for(int i=0; i<s.length(); i++){
                char expected = '0';
                if(i % 2 == 0){
                    expected = '0';
                }
                else{
                    expected = '1';
                }
                if(s.charAt(i) != expected){
                    mismatch++;
                }
            }
            swaps = Math.min(mismatch/2, swaps);
        }
        return swaps;
    }
}