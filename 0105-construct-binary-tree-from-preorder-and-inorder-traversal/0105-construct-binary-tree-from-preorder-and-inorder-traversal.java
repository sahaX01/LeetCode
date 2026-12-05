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
    HashMap<Integer, Integer> map = new HashMap<>();
    int preIndex = 0;

    public TreeNode construct(int[] preorder, int start, int end){

        // 1. Base case FIRST
        if(start > end){
            return null;
        }

        // 2. Create root
        int rootValue = preorder[preIndex++];
        TreeNode root = new TreeNode(rootValue);

        // 3. Find root index in inorder
        int index = map.get(rootValue);

        // 4. Construct left subtree
        root.left = construct(preorder, start, index-1);

        // 5. Construct right subtree
        root.right = construct(preorder, index+1, end);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i = 0; i < inorder.length; i++){
            map.put(inorder[i], i);
        }

        return construct(preorder, 0, inorder.length-1);
    }
}
