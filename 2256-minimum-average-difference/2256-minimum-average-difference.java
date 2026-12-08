class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long prefix[] = new long[n+1];

        for(int i=0; i<n; i++){
            prefix[i+1] = prefix[i] + nums[i];
        }

        long k = 1;
        long min = Long.MAX_VALUE;
        int ans = -1;
        long total = prefix[prefix.length-1];

        for(int i=1; i<prefix.length; i++){
            
            long left = prefix[i] / k;
            long right = 0;

            if(n-k != 0){
                right = (total-prefix[i])/(n-k);
            }
          long val = Math.abs(left - right);

          if(val<min){
            min = val;
            ans = i - 1;
          }
          k++;
        }

        return ans;
    }
}