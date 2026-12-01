class Solution {
    public int solve(int[] heights) {
        int n = heights.length;

        int nsr[] = new int[n];
        int nsl[] = new int[n]; 

        Stack<Integer> st = new Stack<>();

        for(int i = n-1; i >= 0; i--) {

            while(!st.isEmpty() && heights[i] <= heights[st.peek()]) {
                st.pop();
            }

            if(st.isEmpty()) {
                nsr[i] = n;
            } else {
                nsr[i] = st.peek();
            }

            st.push(i);
        }

        st = new Stack<>();

        for(int i = 0; i < n; i++) {

            while(!st.isEmpty() && heights[i] <= heights[st.peek()]) {
                st.pop();
            }

            if(st.isEmpty()) {
                nsl[i] = -1;
            } else {
                nsl[i] = st.peek();
            }

            st.push(i);
        }

        int maxArea = 0;

        for(int i = 0; i < n; i++) {

            int width = nsr[i] - nsl[i] - 1;

            int currentArea = heights[i] * width;

            maxArea = Math.max(maxArea, currentArea);
        }

        return maxArea;
    }

    public int maximalRectangle(char[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int heights[] = new int[n];
        int max = 0;
        for(int i=0; i<m; i++){     
            for(int j=0; j<n; j++){
              if(matrix[i][j] == '1'){
                heights[j]++;
              }else{
                heights[j] = 0;
              }
            }
            int ans = solve(heights);
            max = Math.max(max, ans);
        }
        return max;
    }
}

// 1. Convert each row into a histogram using consecutive 1s.
// 2. Find NSR and NSL using monotonic increasing stack.
// 3. Width = NSR - NSL - 1.
// 4. Area = heights[i] * width.
// 5. Repeat for every row and maintain global maximum.