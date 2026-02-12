package BinaryTree;

import java.util.*;

public class CstrctBTUseInAndPreorder {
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

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length;

        return buildTree(preorder, 0, n - 1, inorder, 0, n - 1);
    }

    // psi->preorder strt idx, pei->preorder ending idx, isi->inorder strt idx,
    // iei->inorder ending idx
    public TreeNode buildTree(int[] preorder, int psi, int pei, int[] inorder, int isi, int iei) {
        if (isi > iei)
            return null;

        // int idx = isi;
        // while(inorder[idx] != preorder[psi]) idx++;

        // Use a HashMap<Integer, Integer> to store the index of every inorder value.
        Map<Integer, Integer> inMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inMap.put(inorder[i], i);
        }
        int idx = inMap.get(preorder[psi]);

        int colse = idx - isi; // colse->count of left subtree elements

        TreeNode node = new TreeNode(preorder[psi]);

        node.left = buildTree(preorder, psi + 1, psi + colse, inorder, isi, idx - 1);
        node.right = buildTree(preorder, psi + colse + 1, pei, inorder, idx + 1, iei);

        return node;
    }

    // input_section======================
    public static void display(TreeNode node) {
        if (node == null) {
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append((node.left != null ? node.left.val : "."));
        sb.append(" -> " + node.val + " <- ");
        sb.append((node.right != null ? node.right.val : "."));

        System.out.println(sb.toString());

        display(node.left);
        display(node.right);
    }

    public static void printInorder(TreeNode root) {
        if (root == null)
            return;
        printInorder(root.left);
        System.out.print(root.val + " ");
        printInorder(root.right);
    }

    public static void main(String[] args) {
        CstrctBTUseInAndPreorder treeBuilder = new CstrctBTUseInAndPreorder();

        int[] preorder = { 3, 9, 20, 15, 7 };
        int[] inorder = { 9, 3, 15, 20, 7 };

        TreeNode root = treeBuilder.buildTree(preorder, inorder);
        // printInorder(root); // should print the inorder sequence: 9 3 15 20 7

        /*
                Expected output:
                            3
                           / \
                          9   20
                              / \
                             15  7    
         */

        display(root);
    }
}
