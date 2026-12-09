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
    int i = 0;
    public TreeNode helper(int[] preorder, int upperBound){
        
        if(i >= preorder.length || preorder[i] > upperBound){
            return null;
        }
        TreeNode root = new TreeNode(preorder[i]);
        i++;
        root.left = helper(preorder, root.val);
        root.right = helper(preorder, upperBound);

        return root;
    }
    public TreeNode bstFromPreorder(int[] preorder) {
        return helper(preorder, Integer.MAX_VALUE);
    }
}

// BST from Preorder – Core Intuition //
// 1. Preorder follows Root → Left → Right.
// 2. Use a global index i to track the current element across recursive calls.
// 3. Create a node using preorder[i], then increment i.
// 4. Build the left subtree with root.val as the upper bound.
// 5. Build the right subtree with the parent's upperBound.
// 6. If i exceeds array length or preorder[i] > upperBound, return null.