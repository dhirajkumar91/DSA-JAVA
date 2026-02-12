package BinaryTree;

import java.util.HashMap;

public class CstrctBTUseInAndPostorder {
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

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if(inorder == null || postorder == null || inorder.length != postorder.length) 
            return null;
        
        HashMap<Integer, Integer> hm = new HashMap<Integer, Integer>();

        for(int i=0; i<inorder.length; i++) {
            hm.put(inorder[i], i);
        }

        return buildTreePostIn(inorder, 0, inorder.length-1, postorder, 0, postorder.length-1, hm);
    }

    private TreeNode buildTreePostIn(int[] inorder, int is, int ie, int[] postorder, int ps, int pe, HashMap<Integer, Integer> hm) {
        if(ps>pe || is>ie) return null;

        TreeNode root = new TreeNode(postorder[pe]);

        int inRoot = hm.get(postorder[pe]);
        int numsLeft = inRoot - is;
        root.left = buildTreePostIn(inorder, is, inRoot-1, postorder, ps, ps+numsLeft-1, hm);
        root.right = buildTreePostIn(inorder, inRoot+1, ie, postorder, ps+numsLeft, pe-1, hm);

        return root;
    }

    // to display the output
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

    public static void main(String[] args) {
        CstrctBTUseInAndPostorder treeBuilder = new CstrctBTUseInAndPostorder();

        int[] postorder = { 40, 50, 20, 60, 30, 10 };
        int[] inorder = { 40, 20, 50, 10, 60, 30 };

        TreeNode root = treeBuilder.buildTree(inorder, postorder);

        /*
                Expected output:
                            10
                           /  \
                         20    30
                        /  \   / \
                       40  50 60  null 
         */

        display(root);
    }
}
