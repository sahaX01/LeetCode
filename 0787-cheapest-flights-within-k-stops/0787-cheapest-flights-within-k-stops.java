class Solution {

    // 1. Edge class stores source, destination and flight cost
    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int u, int v, int d) {
            this.src = u;
            this.dest = v;
            this.wt = d;
        }
    }

    // 2. Build directed adjacency list from flights
    public static void creategraph(ArrayList<Edge> graph[], int[][] flights) {

        for (int i = 0; i < flights.length; i++) {

            // Extract source, destination and weight
            int src = flights[i][0];
            int dest = flights[i][1];
            int wt = flights[i][2];

            // Add directed edge: src -> dest with weight wt
            graph[src].add(new Edge(src, dest, wt));
        }
    }

    // 3. Info stores current city, total cost and number of flights
    class Info {
        int src;
        int cost;
        int stops;

        public Info(int src, int cost, int stops) {
            this.src = src;
            this.cost = cost;
            this.stops = stops;
        }
    }

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        // 4. Create adjacency list
        ArrayList<Edge> graph[] = new ArrayList[n];

        // 5. Initialize adjacency list for every city
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList();
        }

        // 6. Build graph using flight information
        creategraph(graph, flights);

        // 7. ans[i] stores minimum cost to reach city i
        int ans[] = new int[n];
        Arrays.fill(ans, Integer.MAX_VALUE);

        // 8. Source city has zero travelling cost
        ans[src] = 0;

        // 9. Create normal FIFO queue for BFS
        Queue<Info> q = new LinkedList<>();

        // 10. Initially: source, cost = 0, flights taken = 0
        q.add(new Info(src, 0, 0));

        // 11. Process BFS until queue becomes empty
        while (!q.isEmpty()) {

            // 12. Remove current state from queue
            Info curr = q.remove();

            // 13. Stop if current path exceeds allowed stops
            if (curr.stops > k) {
                break;
            }

            // 14. Traverse all outgoing edges of current city
            for (int i = 0; i < graph[curr.src].size(); i++) {

                // 15. Get current edge
                Edge e = graph[curr.src].get(i);

                // 16. Extract edge information
                int u = e.src;
                int v = e.dest;
                int wt = e.wt;

                // 17. Check whether new path is cheaper
                //     curr.stops <= k ensures another flight is allowed
                if (curr.cost + wt < ans[v] && curr.stops <= k) {

                    // 18. Update minimum cost of destination city
                    ans[v] = curr.cost + wt;

                    // 19. Add neighbour with updated cost and flight count
                    q.add(new Info(v, ans[v], curr.stops + 1));
                }
            }
        }

        // 20. Return -1 if destination is unreachable
        if (ans[dst] == Integer.MAX_VALUE) {
            return -1;
        }

        // 21. Return minimum cost to reach destination
        return ans[dst];
    }
}