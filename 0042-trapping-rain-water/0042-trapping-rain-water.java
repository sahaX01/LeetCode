class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int rightMost[] = new int[n];
        rightMost[0] = height[0];

        for(int i=1; i<n; i++){
            rightMost[i] = Math.max(rightMost[i-1], height[i]);
        }

        int leftMost[] = new int[n];
        leftMost[n-1] = height[n-1];

        for(int i=n-2; i>=0; i--){
            leftMost[i] = Math.max(leftMost[i+1], height[i]);
        }

        int total_water = 0;

        for(int i=0; i<n; i++){
            int water_level = Math.min(leftMost[i], rightMost[i]);
            int trapped_water = water_level - height[i];
            total_water += trapped_water;
        }

        return total_water;
    }
}