class Solution {
    int n;
    
    Long dp[];
    public long solve(int l, long k, long prefixSum[], long prefixCost[]){
        
        if(l == n){
            return 0;
        }

        if(dp[l] != null){
            return dp[l];
        }

        Long best = Long.MAX_VALUE;
        // [0.......l-1] ka sum
        long costBeforeStart = prefixCost[l];

        // [l.......n-1] ka sum
        long remaingCostSum = prefixCost[n] - costBeforeStart;

        for(int r=l; r<n; r++){
        
          // [l.......r] ka sum
          long subarryCostSum = prefixCost[r+1] - costBeforeStart;
          
          long X = prefixSum[r+1] * subarryCostSum;
          long Y = k * remaingCostSum;

          best = Math.min(best, X + Y + solve(r+1, k, prefixSum, prefixCost));
        }

        return dp[l] = best;
    }
    public long minimumCost(int[] nums, int[] cost, int k) {
        n = nums.length;
        long prefixSum[] = new long[n+1];
        
        for(int i=1; i<n+1; i++){
         prefixSum[i] = prefixSum[i-1] + nums[i-1];
        }

        long prefixCost[] = new long[n+1];

        for(int i=1; i<n+1; i++){
            prefixCost[i] = prefixCost[i-1] + cost[i-1];
        }
        
        dp = new Long[1001];
        return solve(0, (long) k, prefixSum, prefixCost);
    }
}