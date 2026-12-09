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

    TreeNode prev = null;
    // Stores previously visited node during inorder.

    TreeNode first = null;
    // Stores first misplaced node.

    TreeNode second = null;
    // Stores second misplaced node.

    public void Inorder(TreeNode root) {

        if(root == null) return;
        // Base case.

        Inorder(root.left);
        // Visit left subtree.

        if(prev != null && root.val < prev.val) {
            // BST inorder must be sorted.
            // Violation means misplaced nodes found.

            if(first == null) {
                first = prev;
                // First violation: store previous node.
            }

            second = root;
            // Store current node.
            // Update on every violation.
        }

        prev = root;
        // Update previous node.

        Inorder(root.right);
        // Visit right subtree.
    }

    public void recoverTree(TreeNode root) {

        Inorder(root);
        // Find the two swapped nodes.

        int temp = first.val;
        // Store first node's value.

        first.val = second.val;
        // Swap second value into first node.

        second.val = temp;
        // Complete the swap and recover BST.
    }
}