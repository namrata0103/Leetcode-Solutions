class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if(sb.length() > 0){
                char sh = sb.charAt(sb.length() - 1);
                int diff = Math.abs(ch - sh);
                if(diff == 1 || diff == 25){
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}