class Solution {
    public int titleToNumber(String columnTitle) {
        int n = columnTitle.length();
        int ans = 0;
        for(int i=0; i<n; i++){
           int value = columnTitle.charAt(i) - 'A' + 1;
           ans = ans * 26 + value;
        }
        return ans;
    }
}