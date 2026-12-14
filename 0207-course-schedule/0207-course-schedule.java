class Solution {

    // Checks whether a cycle exists starting from src
    public boolean isCycle(int src, boolean vis[], boolean stack[], int[][] edges) {

        vis[src] = true;       // Mark node as visited
        stack[src] = true;     // Add node to current DFS path

        for (int i = 0; i < edges.length; i++) {

            int u = edges[i][1];  // Prerequisite node
            int v = edges[i][0];  // Dependent course

            if (u == src) {      // Check outgoing edges from src

                if (!vis[v]) {   // If adjacent node is unvisited

                    if (isCycle(v, vis, stack, edges)) {
                        return true; // Cycle found in recursive call
                    }

                } else if (stack[v]) {
                    return true; // Visited node in current path = cycle
                }
            }
        }

        stack[src] = false;  // Backtrack: remove node from current path

        return false;        // No cycle found from this node
    }

    public boolean canFinish(int numCourses, int[][] edges) {

        int n = numCourses;

        boolean vis[] = new boolean[n];    // Tracks visited nodes
        boolean stack[] = new boolean[n];  // Tracks current DFS path
        // Because a graph can have multiple disconnected components, and we must check every component for cycles.
        for (int i = 0; i < n; i++) {      // Check every course

            if (!vis[i]) {                 // Skip already visited nodes

                if (isCycle(i, vis, stack, edges)) {
                    return false;         // Cycle means courses cannot finish
                }
            }
        }

        return true; // No cycle, all courses can be completed
    }
}