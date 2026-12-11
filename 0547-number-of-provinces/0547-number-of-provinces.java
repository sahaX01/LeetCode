class Solution {
    public void dfs(int node, ArrayList<Integer> graph[], boolean[] vis){
        vis[node] = true;

        for(int edge : graph[node]){
            if(!vis[edge]){
                dfs(edge, graph, vis);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        
        ArrayList<Integer> graph[] = new ArrayList[n];
        for(int i=0; i<n; i++){
            graph[i] = new ArrayList<>();
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
              if(isConnected[i][j] == 1 && i != j){
                graph[i].add(j);
              }
            }
        }

        boolean vis[] = new boolean[n];
        int count = 0;

        for(int i=0; i<n; i++){
            if(!vis[i]){
                dfs(i, graph, vis);
                count++;
            }
        }

        return count;
    }
}