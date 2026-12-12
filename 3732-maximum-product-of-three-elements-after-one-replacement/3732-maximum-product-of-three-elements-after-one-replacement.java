class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        long x = Math.abs((long) nums[0] * nums[1]);
        long y = Math.abs((long) nums[n-1] * nums[n-2]);
        long z = Math.abs((long) nums[0] * nums[n-1]);

        long max = Math.max(x, Math.max(y, z));

        return max * 100000L;
    }
}