class Solution {
    public int arrangeCoins(int n) {
        int row = 0;
        int i = 1;
        while(n>=i){
          n = n - i;
          i++;
          row++;
        }

        return row;
    }
}