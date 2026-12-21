class Solution {
    int parent[];
    int rank[];
    
    public int find(int x){
        if(parent[x] == x) return x;
        
        return find(parent[x]);
    }
    public void union(int a, int b){
         
    int parA = find(a);
    int parB = find(b);

    if(rank[parA] == rank[parB]){
        rank[parA]++;
        parent[parB] = parA;
    }
    else if(rank[parA] > rank[parB]){
        parent[parB] = parA;
    }
    else if(rank[parA] < rank[parB]){
        parent[parA] = parB;
    }
    }
    public int removeStones(int[][] stones) {
        int n = stones.length;
        parent = new int[n];
        rank = new int[n];

        for(int i=0; i<n; i++){
            parent[i] = i;
        }

        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                if(stones[i][0] == stones[j][0] ||
                stones[i][1] == stones[j][1]){
                    union(i, j);
                }
            }
        }

        int components = 0;

        for(int i=0; i<n; i++){
            if(find(i) == i){
                components++;
            }
        }

        return n - components;
    }
}