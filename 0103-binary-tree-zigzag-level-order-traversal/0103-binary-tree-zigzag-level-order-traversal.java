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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        // 1. Create result list to store all levels.
        List<List<Integer>> result = new ArrayList<>();

        // 2. Handle empty tree.
        if(root == null){
            return result;
        }

        // 3. Initialize Queue for BFS and add root.
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        // 4. Track traversal direction.
        boolean LeftToRight = true;

        while(!q.isEmpty()){

            // 5. Create list and stack for current level.
            List<Integer> level = new ArrayList<>();
            Stack<Integer> st = new Stack<>();

            // 6. Get current level size.
            int size = q.size();

            // 7. Process all nodes of current level.
            for(int i = 0; i < size; i++){

                // 8. Remove node from queue.
                TreeNode node = q.poll();

                // 9. Store value according to direction.
                if(LeftToRight){
                    level.add(node.val);
                }else{
                    st.push(node.val);
                }

                // 10. Add children to queue for next level.
                if(node.left != null){
                    q.add(node.left);
                }
                if(node.right != null){
                    q.add(node.right);
                }
            }

            // 11. Toggle direction for next level.
            LeftToRight = !LeftToRight;

            // 12. Pop stack to reverse alternate level.
            while(!st.isEmpty()){
                level.add(st.pop());
            }

            // 13. Add completed level to result.
            result.add(level);
        }

        // 14. Return final zigzag traversal.
        return result;
    }
}

// Time Complexity: O(N)
// Space Complexity: O(N)