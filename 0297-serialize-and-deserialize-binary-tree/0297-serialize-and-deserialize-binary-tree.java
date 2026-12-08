/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root == null) return "";
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        StringBuilder s = new StringBuilder();

        while(!q.isEmpty()){
            TreeNode curr = q.poll();
            
            if(curr == null){
                s.append("# ");
                continue;
            }
            s.append(curr.val+" ");
            q.add(curr.left);
            q.add(curr.right);
        }

        return s.toString();
    }
// Serialize (Tree → String)
// 1. Use Level Order BFS to traverse the tree.
// 2. Store each node's value in a StringBuilder.
// 3. Store # for null nodes to preserve the tree structure.
// 4. Return the generated string.

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data == "") return null;
        Queue<TreeNode> q = new LinkedList<>();
        String value[] = data.split(" ");
        TreeNode root = new TreeNode(Integer.parseInt(value[0]));
        q.add(root);

        for(int i=1; i<value.length; i++){
            TreeNode parent = q.poll();
            if(!value[i].equals("#")){
                TreeNode node = new TreeNode(Integer.parseInt(value[i]));
                parent.left = node;
                q.add(node);
            }
            if(!value[++i].equals("#")){
                TreeNode node = new TreeNode(Integer.parseInt(value[i]));
                parent.right = node;
                q.add(node);
            }
        }
        return root;
    }
}

// Deserialize (String → Tree)
// 1. Split the string into node values.
// 2. Create the root using the first value.
// 3. Use a queue to process parent nodes level by level.
// 4. Read two values for each parent:
//    - First → Left child.
//    - Second → Right child.
// 5. If the value is #, keep that child null; otherwise, create and enqueue the node.


// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));