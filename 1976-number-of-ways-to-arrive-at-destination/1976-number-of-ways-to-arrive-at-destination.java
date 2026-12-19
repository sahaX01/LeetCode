class Solution {
    public int countPaths(int n, int[][] roads) {

        // 1. Create adjacency list
        ArrayList<int[]> graph[] = new ArrayList[n];

        // 2. Initialize adjacency list
        for(int i = 0; i < n; i++){
            graph[i] = new ArrayList<>();
        }

        // 3. Build undirected weighted graph
        for(int i = 0; i < roads.length; i++){
            int u = roads[i][0];
            int v = roads[i][1];
            int wt = roads[i][2];

            // 4. Add edges in both directions: {neighbour, weight}
            graph[u].add(new int[]{v, wt});
            graph[v].add(new int[]{u, wt});
        }

        // 5. destination[i] = minimum distance to reach node i
        long destination[] = new long[n];

        // 6. ways[i] = number of shortest paths to reach node i
        int ways[] = new int[n];

        // 7. Min Heap: {node, distance}, smallest distance first
        PriorityQueue<long[]> q = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1])
        );

        // 8. Modulo to prevent overflow while counting paths
        int mod = 1000000007;

        // 9. Initialize all distances with infinity
        Arrays.fill(destination, Long.MAX_VALUE);

        // 10. Source has distance 0 and one way to reach itself
        destination[0] = 0;
        ways[0] = 1;

        // 11. Insert source: {node, distance}
        q.add(new long[]{0, 0});

        // 12. Process until PriorityQueue becomes empty
        while(!q.isEmpty()){

            // 13. Extract node with minimum distance
            long curr[] = q.poll();

            int u = (int)curr[0];
            long d = curr[1];

            // 14. Ignore outdated queue entries
            if(d > destination[u]){
                continue;
            }

            // 15. Traverse all adjacent nodes
            for(int i = 0; i < graph[u].size(); i++){

                // 16. Extract neighbour and road travel time
                int neighbour = graph[u].get(i)[0];
                int time = graph[u].get(i)[1];

                // 17. Calculate new distance
                long newDist = d + time;

                // 18. Case 1: Found a shorter path
                if(newDist < destination[neighbour]){

                    // 19. Update minimum distance
                    destination[neighbour] = newDist;

                    // 20. Copy number of shortest paths
                    ways[neighbour] = ways[u];

                    // 21. Push updated node into Min Heap
                    q.add(new long[]{neighbour, newDist});
                }

                // 22. Case 2: Found another shortest path
                else if(newDist == destination[neighbour]){

                    // 23. Add number of shortest paths
                    ways[neighbour] = (ways[neighbour] + ways[u]) % mod;
                }
            }
        }

        // 24. Return number of shortest paths to destination
        return ways[n-1];
    }
}