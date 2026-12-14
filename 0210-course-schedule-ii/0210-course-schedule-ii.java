class Solution {

    // Detect cycle using DFS and recursion stack
    public boolean isCycle(int src, boolean[] vis, boolean[] stack, int[][] edges) {
        vis[src] = true;       // Mark node visited
        stack[src] = true;     // Add node to current DFS path

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][1];
            int v = edges[i][0];

            if (u == src) {    // Check outgoing neighbours
                if (!vis[v]) {
                    if (isCycle(v, vis, stack, edges)) {
                        return true; // Cycle found in DFS
                    }
                } 
                else if (stack[v]) {
                    return true; // Back edge = cycle
                }
            }
        }

        stack[src] = false;    // Remove node while backtracking
        return false;
    }

    // Generate topological ordering using DFS
    public void topoOrder(int src, boolean[] vis, Stack<Integer> st, int[][] edges, int n) {
        vis[src] = true;       // Mark current node visited

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][1];
            int v = edges[i][0];

            if (u == src) {
                if (!vis[v]) {
                    topoOrder(v, vis, st, edges, n); // Visit neighbour
                }
            }
        }

        st.push(src);          // Push after visiting all neighbours
    }

    public int[] findOrder(int numCourses, int[][] edges) {
        int n = numCourses;

        boolean vis[] = new boolean[n];
        boolean stack[] = new boolean[n];

        // Step 1: Check cycle in every component
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                if (isCycle(i, vis, stack, edges)) {
                    return new int[]{}; // Cycle exists
                }
            }
        }

        // Step 2: Reset visited array for topological sorting
        vis = new boolean[n];
        Stack<Integer> st = new Stack<>();

        // Step 3: Visit every unvisited course
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                topoOrder(i, vis, st, edges, n);
            }
        }

        // Step 4: Store reverse DFS finishing order
        int ans[] = new int[n];
        int i = 0;

        while (!st.isEmpty()) {
            ans[i++] = st.pop();
        }

        return ans;
    }
}