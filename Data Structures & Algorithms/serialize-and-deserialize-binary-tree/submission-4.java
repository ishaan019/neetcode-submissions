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
        List<String> list = new ArrayList<>();
        serializeDfs(root, list);
        return String.join(",", list);
    }

    private void serializeDfs(TreeNode node, List<String> list) {
        if(node == null) {
            list.add("N");
            return;
        }

        //preorder
        list.add(node.val + "");
        serializeDfs(node.left, list);
        serializeDfs(node.right, list);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {

        String[] arr = data.split(",");

        return desDfs(arr); 
    }

    int idx = 0;
    private TreeNode desDfs(String[] arr) {
        if(arr[idx].equals("N")) {
            idx++;
            return null;
        }

        String str = arr[idx];
        TreeNode node = new TreeNode(Integer.valueOf(str));
        idx++;
        node.left = desDfs(arr);
        node.right = desDfs(arr);

        return node;
    }
}
