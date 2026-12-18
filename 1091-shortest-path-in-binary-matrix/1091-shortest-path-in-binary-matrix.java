class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;

        if(grid[0][0] == 1 || grid[n-1][n-1] == 1){
            return -1;
        }

        int dir[][] = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},  {0, 1},
            {1, -1},  {1, 0},  {1, 1}
        };

        int[][] dist = new int[n][n];

        for(int row[] : dist){
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        Queue<int[]> q = new LinkedList<>();

        dist[0][0] = 1;

        q.add(new int[]{0, 0, 1});

        while(!q.isEmpty()){

            int[] curr = q.poll();
            
            int r = curr[0];
            int c = curr[1];
            int d = curr[2];

            if(d > dist[r][c]) continue;

            if(r == n-1 && c == n-1){
                return d;
            }

            for(int i=0; i<8; i++){

                int nx = r + dir[i][0];
                int ny = c + dir[i][1];
                
                if(nx >= 0 && ny >= 0 && nx < n && ny < n && grid[nx][ny] == 0){
                    
                    int newDist = d + 1;
                    if(newDist < dist[nx][ny]){

                        dist[nx][ny] = newDist;

                        q.add(new int[]{nx, ny, newDist});
                    }
                }
            }
        }

        return -1;
    }
}