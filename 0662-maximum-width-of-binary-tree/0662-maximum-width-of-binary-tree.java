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
        long index;

        Pair(TreeNode node, long index) {
            this.node = node;
            this.index = index;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {

        if (root == null)
            return 0;

        int max = 0;

        Deque<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));

        while (!q.isEmpty()) {

            int size = q.size();

            long firstIndex = q.peekFirst().index;
            long lastIndex = 0;

            while (size-- > 0) {
                Pair p = q.poll();
                TreeNode node = p.node;
                long i = p.index;
                lastIndex = i;
                if (node.left != null) {
                    q.add(new Pair(node.left, 2 * i + 1));
                }
                if (node.right != null) {
                    q.add(new Pair(node.right, 2 * i + 2));
                }
            }
            
            max = (int) Math.max(max, lastIndex - firstIndex + 1);
        }

        return max;
    }
}
//  Core intuition
//  Use BFS (Level Order Traversal).
//  Assign an index to every node as if the tree were a complete binary tree.
//  The width of a level includes the gaps between its leftmost and rightmost nodes.