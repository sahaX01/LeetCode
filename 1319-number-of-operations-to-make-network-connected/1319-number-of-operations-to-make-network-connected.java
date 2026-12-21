class Solution {
    public void dfs(int node, boolean vis[], ArrayList<Integer> graph[]) {
        vis[node] = true;
        for (int neigh : graph[node]) {
            if (!vis[neigh]) {
                dfs(neigh, vis, graph);
            }
        }
    }

    public int makeConnected(int n, int[][] connections) {
        if (connections.length < n - 1)
            return -1;

        ArrayList<Integer> graph[] = new ArrayList[n];
        boolean vis[] = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < connections.length; i++) {
            int u = connections[i][0];
            int v = connections[i][1];
            graph[u].add(v);
            graph[v].add(u);
        }

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                count++;
                dfs(i, vis, graph);
            }
        }

        return count - 1;
    }
}