class Solution {
    int r1 = -1;
    int c1 = -1;
    int r2 = -1;
    int c2 = -1;
    ArrayList<int[]> result = new ArrayList<>();
    int dir[][] = { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 } };

    public void dfs(int land[][], int i, int j) {
        r2 = Math.max(i, r2);
        c2 = Math.max(j, c2);

        for (int d = 0; d < 4; d++) {
            int nx = i + dir[d][0];
            int ny = j + dir[d][1];

            if (nx >= 0 && ny >= 0 && nx < land.length && ny < land[0].length &&
                    land[nx][ny] == 1) {
                land[nx][ny] = 0;
                dfs(land, nx, ny);
            }
        }
    }

    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){

                if(land[i][j] == 1){
                    r1 = i;
                    c1 = j;
                    r2 = i;
                    c2 = j;
                    land[i][j] = 0;
                    dfs(land, i, j);
                    result.add(new int[]{r1, c1, r2, c2});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}