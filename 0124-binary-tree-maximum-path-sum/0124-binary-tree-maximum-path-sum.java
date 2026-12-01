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
    int maxSum;

    public int solve(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftSum = solve(root.left);
        int rightSum = solve(root.right);

        // Case 1: Path includes both left and right subtrees
        int leftRightPathSum = leftSum + rightSum + root.val;

        // Case 2: Path includes either left or right subtree
        int oneSidePathSum = Math.max(leftSum, rightSum) + root.val;

        // Case 3: Path contains only the current node
        int onlyRootPathSum = root.val;

        // Update the maximum path sum
        maxSum = Math.max(maxSum,
                Math.max(leftRightPathSum,
                Math.max(oneSidePathSum, onlyRootPathSum)));

        // Return the best one-sided path to parent
        return Math.max(oneSidePathSum, onlyRootPathSum);
    }

    public int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE;
        solve(root);
        return maxSum;
    }
}