class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length+1;
        ArrayList<Integer> graph[] = new ArrayList[n+1];

        for(int i=0; i<n+1; i++){
            graph[i] = new ArrayList<>();
        }

        for(int i=0; i<edges.length; i++){
           int u = edges[i][0];
           int v = edges[i][1];

           graph[u].add(v);
           graph[v].add(u);
        }

        int center = Integer.MIN_VALUE;

        for(int i=1; i<n+1; i++){
            if(graph[i].size() > center){
                center = i;
            }
        }

        return center;
        // TC -> O(N)
        // SC -> O(N)
    }
}