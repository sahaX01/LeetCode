class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        // 1. Get grid size.
        int n = grid.length; 
        
        // 2. Return -1 if start or destination is blocked.
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1) return -1;
        
        // 3. Store all 8 possible movement directions.
        int dir[][] = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},  {0, 1},
            {1, -1},  {1, 0},  {1, 1}
        };
        
        int[][] dist = new int[n][n];

        // 4. Initialize all distances with infinity.
        for(int row[] : dist){
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        
        Queue<int[]> q = new LinkedList<>();

        dist[0][0] = 1;
        // 5. Start BFS from (0,0), distance = 1.
        q.add(new int[]{0, 0, 1});

        while(!q.isEmpty()){

            int[] curr = q.poll();

            // 6. Extract current row, column and distance.
            int r = curr[0];
            int c = curr[1];
            int d = curr[2];
            
            // 7. Skip outdated queue entries.
            if(d > dist[r][c]) continue;
            
            // 8. Destination reached: return shortest distance.
            if(r == n-1 && c == n-1) return d;
            

            for(int i = 0; i < 8; i++){
                
                // 9. Calculate neighboring cell coordinates.
                int nx = r + dir[i][0];
                int ny = c + dir[i][1];
                
                // 10. Check boundaries and ensure cell is not blocked.
                if(nx >= 0 && ny >= 0 && nx < n && ny < n &&
                   grid[nx][ny] == 0){
                
                    // 11. Moving to a neighbor costs 1.
                    int newDist = d + 1;
                    
                    // 12. Check if we found a shorter distance.
                    if(newDist < dist[nx][ny]){
                        
                        // 13. Update shortest distance.
                        dist[nx][ny] = newDist;
                        
                        // 14. Add updated cell to queue.
                        q.add(new int[]{nx, ny, newDist});

                    }
                }
            }
        }
         // 15. Destination unreachable.
        return -1;
    }
}