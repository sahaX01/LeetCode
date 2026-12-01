class Solution {
    public int[] applyOperations(int[] nums) {
        int n = nums.length;

        for(int i=0; i<n-1; i++){
            if(nums[i] == nums[i+1]){
                nums[i] = 2 * nums[i];
                nums[i+1] = 0;
                i++;
            }
        }

        int arr[] = new int[n];
        int i = 0;
        for(int x : nums){
            if(x != 0){
                arr[i] = x;
                i++;
            }
        }

        return arr;
    }
}