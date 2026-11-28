class Solution {

    public int solve(int arr[], int k){
        int l = 0;
        int r = 0;
        int n = arr.length;
        int ans = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        while(r<n){
         int x = arr[r];
         map.put(x, map.getOrDefault(x, 0)+1);

         while(map.size() > k){
            int val = arr[l];
            map.put(val, map.get(val)-1);
            if(map.get(val) == 0){
                map.remove(val);
            }
            l++;
         }
         ans += r-l+1;
         r++;
        }

        return ans;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        return solve(nums, k) - solve(nums, k-1);
    }
}