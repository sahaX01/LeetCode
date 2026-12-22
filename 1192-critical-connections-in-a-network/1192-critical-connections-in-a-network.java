class Solution {
    int time = 0;
    int disc[];
    int low[];
    List<List<Integer>> ans;

    public void dfs(int curr, int parent, boolean vis[], ArrayList<Integer> graph[]) {
        vis[curr] = true;
        disc[curr] = low[curr] = ++time; // 1. Assign discovery and low time

        for(int neighbour : graph[curr]) {
            if(!vis[neighbour]) {
                dfs(neighbour, curr, vis, graph); // 2. DFS on unvisited neighbour

                low[curr] = Math.min(low[curr], low[neighbour]); // 3. Update low using child's low

                if(low[neighbour] > disc[curr]) { // 4. If child cannot reach current/ancestor, bridge found
                    ArrayList<Integer> temp = new ArrayList<>();
                    temp.add(curr);
                    temp.add(neighbour);
                    ans.add(temp);
                }
            }
            else if(vis[neighbour] && neighbour != parent) { // 5. Ignore parent, process back edge
                low[curr] = Math.min(low[curr], disc[neighbour]); // 6. Update low using back edge
            }
        }
    }

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        ArrayList<Integer> graph[] = new ArrayList[n];

        for(int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for(List<Integer> edge : connections) {
            int u = edge.get(0);
            int v = edge.get(1);

            graph[u].add(v);
            graph[v].add(u); // 7. Build undirected graph
        }

        disc = new int[n];
        low = new int[n];
        boolean vis[] = new boolean[n];

        ans = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            if(!vis[i]) {
                dfs(i, -1, vis, graph); // 8. Handle disconnected components
            }
        }

        return ans;
    }
}