/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    class Pair {
        TreeNode node;
        int v; // vertical
        int l; // level

        Pair(TreeNode node, int v, int l) {
            this.node = node;
            this.v = v;
            this.l = l;
        }
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {

        // v -> l -> PriorityQueue (sorts values in ascending order)
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();

        // BFS queue stores node, vertical and level
        Queue<Pair> pq = new LinkedList<>();

        if (root == null) return new ArrayList<>();

        // Root starts at vertical = 0, level = 0
        pq.add(new Pair(root, 0, 0));

        while (!pq.isEmpty()) {

            Pair p = pq.poll();
            TreeNode node = p.node;

            // Create vertical entry if absent
            map.putIfAbsent(p.v, new TreeMap<>());

            // Create level entry if absent
            map.get(p.v).putIfAbsent(p.l, new PriorityQueue<>());

            // Store node value in min heap
            map.get(p.v).get(p.l).add(node.val);

            // Left child: vertical - 1, level + 1
            if (node.left != null) {
                pq.add(new Pair(node.left, p.v - 1, p.l + 1));
            }

            // Right child: vertical + 1, level + 1
            if (node.right != null) {
                pq.add(new Pair(node.right, p.v + 1, p.l + 1));
            }
        }

        List<List<Integer>> ans = new ArrayList<>();

        // TreeMap automatically sorts vertical positions
        for (int key : map.keySet()) {
            List<Integer> ll = new ArrayList<>();

            // TreeMap automatically sorts levels
            for (int level : map.get(key).keySet()) {

                PriorityQueue<Integer> temp = map.get(key).get(level);

                // Min heap gives ascending order for same vertical and level
                while (!temp.isEmpty()) {
                    ll.add(temp.poll());
                }
            }

            ans.add(ll);
        }

        return ans;
    }
}
