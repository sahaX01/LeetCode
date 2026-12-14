class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;

        int col[] = new int[n];
        Arrays.fill(col, -1); // -1 = unvisited, 0 and 1 = two colours

        Queue<Integer> q = new LinkedList<>();

        // Check every disconnected component
        for (int i = 0; i < n; i++) {
            if (col[i] == -1) {
                q.add(i);
                col[i] = 0; // Starting node gets colour 0

                while (!q.isEmpty()) {
                    int curr = q.remove();

                    // Visit all neighbours
                    for (int neighbour : graph[curr]) {

                        if (col[neighbour] == -1) {
                            // Assign opposite colour
                            int nextCol = col[curr] == 0 ? 1 : 0;

                            col[neighbour] = nextCol;
                            q.add(neighbour);
                        }
                        // Adjacent nodes cannot have the same colour
                        else if (col[neighbour] == col[curr]) {
                            return false;
                        }
                    }
                }
            }
        }

        return true; // All components successfully coloured
    }
}