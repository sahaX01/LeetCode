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
    HashMap<TreeNode, TreeNode> parent = new HashMap<>();
    ArrayList<Integer> result = new ArrayList<>();

    void Inorder(TreeNode root){
        if(root == null){
            return;
        }

        if(root.left != null){
          parent.put(root.left, root);
          Inorder(root.left);
        }

        if(root.right != null){
            parent.put(root.right, root);
            Inorder(root.right);
        }
    }
    
    void BFS(TreeNode target, int k){
        Queue<TreeNode> q = new LinkedList<>();

        q.add(target);
        int level = 0;
        HashSet<TreeNode> set = new HashSet<>();
        set.add(target);

        while(!q.isEmpty()){
          int n = q.size();
          if(level == k) break;
          
          while(n-->0){
            TreeNode curr = q.poll();

            if(curr.left != null && !set.contains(curr.left)){
                q.add(curr.left);
                set.add(curr.left);
            }
            if(curr.right != null && !set.contains(curr.right)){
                q.add(curr.right);
                set.add(curr.right);
            }
            if(parent.get(curr) != null && !set.contains(parent.get(curr))){
                q.add(parent.get(curr));
                set.add(parent.get(curr));
            }
          }
          level++;
        }

        while(!q.isEmpty()){
            TreeNode curr = q.poll();
            result.add(curr.val);
        }
    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        
        Inorder(root);
        BFS(target, k);

        return result;
    }
}

// 1. Store each node's parent in a HashMap to enable upward traversal.
// 2. Start BFS from the target node.
// 3. Explore left, right, and parent nodes at each level.
// 4. Use HashSet to avoid revisiting nodes.
// 5. Stop at level k and collect all remaining queue elements.