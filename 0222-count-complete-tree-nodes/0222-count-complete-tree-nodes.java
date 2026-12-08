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

    public int getLeftHeight(TreeNode root){
        TreeNode temp = root;
        int lh = 0;
        while(temp != null){
            lh++;
            temp = temp.left;
        }
        
        return lh;
    }
    public int getRightHeight(TreeNode root){
        TreeNode temp = root;
        int rh = 0;
        while(temp != null){
            rh++;
            temp = temp.right;
        }
        
        return rh;
    }
    public int countNodes(TreeNode root) {
        if(root == null) return 0;
        int lh = getLeftHeight(root);
        int rh = getRightHeight(root);

        if(lh == rh){
            return (int)Math.pow(2, lh) - 1;
        }

        return countNodes(root.left) + countNodes(root.right) + 1;
    }
}

// 1. Calculate the leftmost and rightmost heights of the tree.
// 2. If lh == rh, the tree is perfect, so nodes = (2^lh-1).
// 3. Otherwise, recursively count nodes in left and right subtrees and add 1 for the root.
// 4. Repeat until the entire tree is counted.