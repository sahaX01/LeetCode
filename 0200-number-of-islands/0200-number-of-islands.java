class Solution {

    public void dfs(int i, int j, char[][] grid, boolean[][] vis, int m, int n){
        
        if(i<0 || j<0 || i>=m || j>=n || vis[i][j] || grid[i][j] == '0'){
            return;
        }
        vis[i][j] = true;

        dfs(i-1, j, grid, vis, m, n); // top
        dfs(i+1, j, grid, vis, m, n); // bottom
        dfs(i, j+1, grid, vis, m, n); // right
        dfs(i, j-1, grid, vis, m, n); //left
    }
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        boolean vis[][] = new boolean[m][n];
        int islands = 0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == '1' && !vis[i][j]){
                  dfs(i, j, grid, vis, m, n);
                  islands++;
                }
            }
        }

        return islands;
    }
}