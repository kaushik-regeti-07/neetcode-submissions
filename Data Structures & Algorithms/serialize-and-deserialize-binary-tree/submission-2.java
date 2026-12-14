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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        writeTree(root,sb);
        return sb.toString();
    }
    private void writeTree(TreeNode node, StringBuilder sb){
        if(node == null){
            sb.append("#,");
            return;
        }
        sb.append(node.val).append(",");
        writeTree(node.left,sb);
        writeTree(node.right,sb);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] parts = data.split(",");
        Queue<String> tokens = new ArrayDeque<>();
        for(int i=0;i<parts.length;i++){
            tokens.offer(parts[i]);
        }
        return readTree(tokens);
    }
    private TreeNode readTree(Queue<String> tokens){
        String token = tokens.poll();
        if(token.equals("#")){
            return null;
        } 
        TreeNode node = new TreeNode(Integer.parseInt(token));
        node.left = readTree(tokens);
        node.right = readTree(tokens);
        return node;
    }
}
