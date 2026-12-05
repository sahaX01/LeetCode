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
    List<Integer> ans = new ArrayList<>();

    public void RightView(TreeNode node, int level){
        // 1. Base case
        if(node == null) return;

        // 2. First node encountered at each level
        if(level == ans.size()){
            ans.add(node.val);
        }

        // 3. Visit RIGHT first to get the rightmost node
        RightView(node.right, level+1);

        // 4. Visit LEFT afterward
        RightView(node.left, level+1);
    }

    public List<Integer> rightSideView(TreeNode root) {
        RightView(root, 0);

        return ans;
    }
}
