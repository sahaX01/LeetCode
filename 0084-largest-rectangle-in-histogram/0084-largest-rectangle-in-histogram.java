class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;

        int nsr[] = new int[n]; // Next Smaller to Right
        int nsl[] = new int[n]; // Next Smaller to Left

        // Find Next Smaller Element index on Right
        Stack<Integer> st = new Stack<>();

        for(int i = n-1; i >= 0; i--) {

            // Remove elements greater than or equal to current height
            while(!st.isEmpty() && heights[i] <= heights[st.peek()]) {
                st.pop();
            }

            // If no smaller element exists, consider n as boundary
            if(st.isEmpty()) {
                nsr[i] = n;
            } else {
                nsr[i] = st.peek();
            }

            st.push(i);
        }

        st = new Stack<>();

        // Find Next Smaller Element index on Left
        for(int i = 0; i < n; i++) {

            // Remove elements greater than or equal to current height
            while(!st.isEmpty() && heights[i] <= heights[st.peek()]) {
                st.pop();
            }

            // If no smaller element exists, consider -1 as boundary
            if(st.isEmpty()) {
                nsl[i] = -1;
            } else {
                nsl[i] = st.peek();
            }

            st.push(i);
        }

        int maxArea = 0;

        // Calculate maximum rectangle area using each bar as minimum height
        for(int i = 0; i < n; i++) {

            // Width between the smaller elements on both sides
            int width = nsr[i] - nsl[i] - 1;
            
            int currentArea = heights[i] * width;
            maxArea = Math.max(maxArea, currentArea);
        }

        return maxArea;
    }
}