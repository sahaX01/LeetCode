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
    public int solve(TreeNode root){
    if(root == null){
       return 0;
    }
    // Calculate left and right subtree heights
    int lh = solve(root.left);
    int rh = solve(root.right);
    
    // If any subtree is already unbalanced
    if(lh == -1 || rh == -1) {
        return -1;
    }
    // If height difference is greater than 1, tree is unbalanced
    if(Math.abs(lh - rh) > 1){
        return -1;
    }
    // Return current subtree height
    return Math.max(lh, rh) + 1;
}
    public boolean isBalanced(TreeNode root) {
       return solve(root) != -1;
        
    }
}