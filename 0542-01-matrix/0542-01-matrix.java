class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        boolean vis[][] = new boolean[m][n];
        int result[][] = new int[m][n];
        
        for(int i=0; i<m; i++){
            Arrays.fill(result[i], -1);
        }

        Queue<int[]> q = new LinkedList<>();

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
              if(mat[i][j] == 0){
                vis[i][j] = true;
                result[i][j] = 0;
                q.add(new int[]{i, j});
              }
            }
        }
        
        int dir[][] = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        while(!q.isEmpty()){
          int curr[] = q.poll();
          int i = curr[0];
          int j = curr[1];

          for(int d=0; d<4; d++){
            int dx = i + dir[d][0];
            int dy = j + dir[d][1];

            if(dx >= 0 && dy >= 0 && dx < m && dy < n && mat[dx][dy] == 1 && !vis[dx][dy]){
                vis[dx][dy] = true;
                result[dx][dy] = result[i][j] + 1;
                q.add(new int[]{dx, dy});
            }
          }
        }

        return result;
    }
}

// 1. Add all 0 cells to the queue initially (Multi-source BFS) and mark them visited.
// 2. Initialize their distance as 0; all other distances are initially -1.
// 3. Perform BFS in 4 directions (right, left, down, up).
// 4. If a neighbor is inside the grid, contains 1 and is unvisited:
//    - Mark it visited.
//    - Set its distance = current cell's distance + 1.
//    - Add it to the queue.
// 5. BFS explores level by level, so the first time a cell is visited,
//    its distance is the minimum distance to any 0.
// 6. Return the result matrix.