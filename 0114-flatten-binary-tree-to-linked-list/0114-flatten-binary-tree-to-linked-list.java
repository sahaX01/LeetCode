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
    TreeNode NR = null;
    public void flatten(TreeNode root) {

        if(root == null) return;

        flatten(root.right);
        flatten(root.left);

        root.left = null;
        root.right = NR;
        NR = root;
    }
}

// 1. Traverse the tree in Reverse Preorder (Right → Left → Root).
// 2. Maintain NR (Next Right) to track the previously flattened node.
// 3. Set root.left = null and root.right = NR.
// 4. Update NR = root to make the current node the new head of the flattened list.