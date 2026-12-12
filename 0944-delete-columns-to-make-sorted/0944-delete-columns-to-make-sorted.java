class Solution {
    public int minDeletionSize(String[] strs) {
        int m = strs.length;
        int n = strs[0].length();
        int ans = 0;
        for(int j=0; j<n; j++){
            for(int i=1; i<m; i++){
                int x = strs[i].charAt(j) - strs[i-1].charAt(j);
                if(x<0){
                    ans++;
                    break;
                }
            }
        }

        return ans;
    }
}