class Solution {
    int parent[];
    int rank[];

    // 1. Find the ultimate parent of x
    public int find(int x){
        if(parent[x] == x) return x;
        return find(parent[x]); // Recursively find root (path compression missing)
    }

    // 2. Merge two components using union by rank
    public void union(int a, int b){
        int parA = find(a); // Find root of a
        int parB = find(b); // Find root of b

        if(parA == parB) return; // Already in same component

        if(rank[parA] == rank[parB]){
            parent[parB] = parA; // Attach B's root to A's root
            rank[parA]++;         // Increase rank of new root
        }
        else if(rank[parA] > rank[parB]){
            parent[parB] = parA; // Attach smaller rank to larger rank
        }
        else if(rank[parA] < rank[parB]){
            parent[parA] = parB; // Attach smaller rank to larger rank
        }
    }

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();

        // 3. Initialize DSU arrays
        parent = new int[n];
        rank = new int[n];

        for(int i=0; i<n; i++){
            parent[i] = i; // Initially every account is its own parent
        }

        // 4. Store email -> account index
        HashMap<String, Integer> map = new HashMap<>();

        // 5. Merge accounts having common emails
        for(int i=0; i<n; i++){
            for(int j=1; j<accounts.get(i).size(); j++){
                String email = accounts.get(i).get(j);

                if(map.containsKey(email)){
                    union(i, map.get(email)); // Common email: connect accounts
                }else{
                    map.put(email, i); // Store first account containing this email
                }
            }
        }

        // 6. Create an email list for every possible component root
        ArrayList<String> merged[] = new ArrayList[n];
        for(int i=0; i<n; i++){
            merged[i] = new ArrayList<>();
        }

        // 7. Group emails according to their ultimate parent
        for(String email : map.keySet()){
            int root = find(map.get(email)); // Find component root
            merged[root].add(email);         // Add email to that component
        }

        // 8. Construct the final merged accounts
        List<List<String>> ans = new ArrayList<>();

        for(int i=0; i<n; i++){
            if(merged[i].size() == 0) continue; // Skip empty components

            Collections.sort(merged[i]); // Sort emails alphabetically

            List<String> temp = new ArrayList<>();
            temp.add(accounts.get(i).get(0)); // Add account owner's name
            temp.addAll(merged[i]);           // Add all merged emails

            ans.add(temp); // Add merged account to answer
        }

        return ans; // Return final result
    }
}