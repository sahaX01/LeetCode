
class Solution {
    public int[][] validArrangement(int[][] pairs) {

        HashMap<Integer, Deque<Integer>> map = new HashMap<>();
        HashMap<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate outdegree - indegree
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            map.putIfAbsent(u, new ArrayDeque<>());
            map.get(u).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int key : degree.keySet()) {
            if (degree.get(key) == 1) {
                start = key;
                break;
            }
        }

        // Hierholzer's Algorithm
        Stack<Integer> st = new Stack<>();
        List<Integer> path = new ArrayList<>();

        st.push(start);

        while (!st.isEmpty()) {

            int node = st.peek();

            if (map.containsKey(node) && !map.get(node).isEmpty()) {

                int next = map.get(node).pollLast();
                st.push(next);

            } else {
                path.add(st.pop());
            }
        }

        // Reverse the path
        Collections.reverse(path);

        // Convert node path into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}
