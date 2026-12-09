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
class BSTIterator {
    Stack<TreeNode> s = new Stack<>();

    void LeftMostNodes(TreeNode root){
        while(root != null){
            s.push(root);
            root = root.left;
        }
    }
    public BSTIterator(TreeNode root) {
        LeftMostNodes(root);
    }
    
    public int next() {
        TreeNode ans = s.peek();
        s.pop();
        if(ans.right != null){
            LeftMostNodes(ans.right);
        }
        return ans.val;
    }
    
    public boolean hasNext() {
        return s.size() > 0;
    }
}

// BST Iterator – Core Intuition //
// 1. Use a Stack to perform inorder traversal (Left → Root → Right).
// 2. LeftMostNodes() pushes all leftmost nodes onto the stack.
// 3. Constructor initializes the stack with the root's left path.
// 4. next() pops the top node (smallest available value).
// 5. If the popped node has a right child, push its leftmost path.
// 6. hasNext() checks whether the stack is empty.

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */