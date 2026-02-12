package BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

//Serialize and Deserialize Binary Tree(Note: Here, we are using level order traversal)
//Serialization means converting the structure of Tree to string including the null nodes.
//Deserialization means converting the serialized data to tree.
public class SerializeNDeserializeBT {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        public TreeNode(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }
    public String serialize(TreeNode root) {
        if(root == null) return "";
        Queue<TreeNode> q = new LinkedList<>();
        StringBuilder res = new StringBuilder();
        q.add(root);

        while(!q.isEmpty()) {
            TreeNode node = q.poll();
            if(node == null) {
                res.append("n ");
                continue;
            }
            res.append(node.val + " ");
            q.add(node.left);
            q.add(node.right);
        }
        return res.toString();
    }

    public TreeNode deserialize(String data) {
        // if(data == "") return null; //or
        if(data.isEmpty()) return null;
        Queue<TreeNode> q = new LinkedList<>();
        String[] values = data.split(" ");
        TreeNode root = new TreeNode(Integer.parseInt(values[0]));
        q.add(root);
        for(int i=1; i<values.length; i++) {
            TreeNode parent = q.poll();
            if(!values[i].equals("n")) {
                TreeNode left = new TreeNode(Integer.parseInt(values[i]));
                parent.left = left;
                q.add(left);
            }
            if(!values[++i].equals("n")) {
                TreeNode right = new TreeNode(Integer.parseInt(values[i]));
                parent.right = right;
                q.add(right);
            }
        }
        return root;
    }

    public static void display(TreeNode node) {
        if (node == null) return;
        
        String left = node.left != null ? String.valueOf(node.left.val) : ".";
        String right = node.right != null ? String.valueOf(node.right.val) : ".";
        System.out.println(left + " -> " + node.val + " <- " + right);
    
        display(node.left);
        display(node.right);
    }
    
    public static void main(String[] args) {
        SerializeNDeserializeBT codec = new SerializeNDeserializeBT();

    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.right = new TreeNode(3);
    root.right.left = new TreeNode(4);
    root.right.right = new TreeNode(5);

    String serialized = codec.serialize(root);
    System.out.println("Serialized: " + serialized);

    TreeNode deserializedRoot = codec.deserialize(serialized);
    System.out.println("Deserialized Tree Structure:");
    display(deserializedRoot);
    }
}
