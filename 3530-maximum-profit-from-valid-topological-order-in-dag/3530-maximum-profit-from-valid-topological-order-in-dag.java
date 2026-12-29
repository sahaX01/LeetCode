class Solution {
    int dp[];

    public int solve(int mask, ArrayList<Integer> graph[], int[] score, int[] indegree, int n){
        if(Integer.bitCount(mask) == n){ // 1. All nodes selected
            return 0;
        }

        if(dp[mask] != -1){ // 2. Return previously calculated answer
            return dp[mask];
        }

        int pos = Integer.bitCount(mask) + 1; // 3. Current position = selected nodes + 1
        int max = 0;

        for(int i=0; i<n; i++){
            if(indegree[i] != 0) continue; // 4. Node must have indegree 0
            if((mask & (1<<i)) != 0) continue; // 5. Skip already selected nodes

            for(int neigh : graph[i]){
                indegree[neigh]--; // 6. Temporarily remove dependency
            }

            int profit = (pos * score[i]) + solve(mask | (1<<i), graph, score, indegree, n); // 7. Select node and calculate remaining profit
            max = Math.max(max, profit); // 8. Maximize profit

            for(int neigh : graph[i]){
                indegree[neigh]++; // 9. Backtrack and restore indegree
            }
        }

        return dp[mask] = max; // 10. Memoize maximum profit
    }

    public int maxProfit(int n, int[][] edges, int[] score) {
        ArrayList<Integer> graph[] = new ArrayList[n];
        int indegree[] = new int[n];

        for(int i=0; i<n; i++){
            graph[i] = new ArrayList<>();
        }

        for(int i=0; i<edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            graph[u].add(v);
            indegree[v]++;
        }

        dp = new int[1<<n];
        Arrays.fill(dp, -1);

        return solve(0, graph, score, indegree, n);
    }
}