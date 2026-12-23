class Solution {
    public long appealSum(String s) {
        long result = 0;

        int lastIndex[] = new int[26];
        Arrays.fill(lastIndex, -1);
        int n = s.length();

        for(int i=0; i<n; i++){
            int ch = s.charAt(i) - 'a';
            int leftStart = i - lastIndex[ch];
            int rightStart = n - i; 
            result += 1L * leftStart * rightStart;
            lastIndex[ch] = i;
        }

        return result;
    }
}