class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int ans[] = new int[n];
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<n; i++){
            map.put(nums[i], i);
        }

        int m = operations.length;
        for(int i=0; i<m; i++){
            int find = operations[i][0];
            int replace = operations[i][1];

            if(map.containsKey(find)){
                int key = find;
                int value = map.get(key);

                map.remove(find);
                key = replace;
                map.put(key, value);
            }
        }
        
        for(int key : map.keySet()){
            int idx = map.get(key);
            ans[idx] = key;
        }

        return ans;
    }
}