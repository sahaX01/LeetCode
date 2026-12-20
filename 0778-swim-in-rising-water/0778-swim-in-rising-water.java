class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int dist[][] = new int[n][n];

        for(int i=0; i<n; i++){
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }

        dist[0][0] = grid[0][0];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b)-> Integer.compare(a[2], b[2]));

        pq.add(new int[]{0, 0, grid[0][0]});
        
        int dir[][] = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        while(!pq.isEmpty()){
            int curr[] = pq.poll();
            int r = curr[0];
            int c = curr[1];
            int time = curr[2];
            
            if(r == n-1 && c == n-1){
                return time;
            }

            if(time > dist[r][c]){
                continue;
            }

            for(int d=0; d<4; d++){
                int nx = r + dir[d][0];
                int ny = c + dir[d][1];

                if(nx >= 0 && ny >= 0 && nx < n && ny < n){
                    int newTime = Math.max(time, grid[nx][ny]);
                    if(newTime < dist[nx][ny]){
                        dist[nx][ny] = newTime;
                        pq.add(new int[]{nx, ny, newTime});
                    }
                }
            }
        }

        return -1;
    }
}