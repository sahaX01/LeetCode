class Solution {
    public int[] numberOfPairs(int[] nums) {
        int n = nums.length;
        int arr[] = new int[2];

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int x : nums){
            map.put(x, map.getOrDefault(x, 0)+1);
        }
        
        int pair = 0;
        int remain = 0;
        for(int key : map.keySet()){
          int rem = map.get(key) % 2;
          int val = map.get(key) / 2;

          pair = pair + val;
          remain = remain + rem;
        }

        arr[0] = pair;
        arr[1] = remain;

        return arr;
    }
}