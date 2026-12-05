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
    int preIndex;

    public TreeNode construct(int postorder[], int start, int end){

        // 1. Base case
        if(start > end){
            return null;
        }

        // 2. Pick root from reverse postorder
        int rootValue = postorder[preIndex--];
        TreeNode root = new TreeNode(rootValue);

        // 3. Find root index in inorder
        int index = map.get(rootValue);

        // 4. Construct RIGHT subtree first because reverse postorder used here
        // Original Postorder: L → R → D , Reverse Postorder: D → R → L
        root.right = construct(postorder, index+1, end);

        // 5. Construct LEFT subtree
        root.left = construct(postorder, start, index-1);

        return root;
    }

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        preIndex = postorder.length-1;

        // 6. Store inorder indices
        for(int i=0; i<inorder.length; i++){
            map.put(inorder[i], i);
        }

        return construct(postorder, 0, inorder.length-1);
    }
}
