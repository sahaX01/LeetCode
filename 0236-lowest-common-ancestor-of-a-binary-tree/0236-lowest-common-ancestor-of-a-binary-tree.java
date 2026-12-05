/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        // 1. Base case
        if(root == null) return null;

        // 2. If current node is p or q
        if(root == p || root == q) return root;

        // 3. Search in left and right subtree
        TreeNode leftLCA = lowestCommonAncestor(root.left, p, q);
        TreeNode rightLCA = lowestCommonAncestor(root.right, p, q);

        // 4. If both sides contain p and q, current node is LCA
        if(leftLCA != null && rightLCA != null) return root;

        // 5. Otherwise return the non-null result
        else if(leftLCA != null) return leftLCA;
        else if(rightLCA != null) return rightLCA;

        // 6. Neither subtree contains p or q
        return null;
    }
}
