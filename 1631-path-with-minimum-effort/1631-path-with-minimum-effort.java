class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        int dir[][] = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        int dest[][] = new int[m][n];

        for(int row[] : dest){
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        
        dest[0][0] = 0;
        pq.add(new int[]{0, 0, 0});

        while(!pq.isEmpty()){
            int curr[] = pq.poll();

            int r = curr[0];
            int c = curr[1];
            int d = curr[2];
            
            if(d > dest[r][c]) continue;

            if(r == m-1 && c == n-1) return d;

            for(int i=0; i<4; i++){
                int nx = r + dir[i][0];
                int ny = c + dir[i][1];
                  
                if(nx >= 0 && ny >= 0 && nx < m && ny < n){
                    int newDist = Math.max(d, Math.abs(heights[nx][ny] - heights[r][c]));
                    if(newDist < dest[nx][ny]){
                        dest[nx][ny] = newDist;
                        pq.add(new int[]{nx, ny, newDist});
                    }
                }
            }
        }

        return 0;
    }
}