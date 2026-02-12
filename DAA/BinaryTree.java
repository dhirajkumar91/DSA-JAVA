package DAA;

public class BinaryTree {
    static Node root;

    static class Node {
        Node left;
        Node right;
        int data;

        public Node(int val) {
            this.data = val;
            this.left = null;
            this.right = null;
        }
    }

    public static Node buildTree(Node root, int data) {
        Node newNode = new Node(data);
        if (root == null) {
            //return new Node(data);
            root = newNode;
            return root;
        }

        if (data < root.data) {
            root.left = buildTree(root.left, data);
        } else {
            root.right = buildTree(root.right, data);
        }

        return root;
    }

    public static void preorder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void postorder(Node root) {
        if (root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    public static int height(Node root) {
        if(root == null) {
            return 0;
        }

        int leftHt = height(root.left);
        int rightHt = height(root.right);
        return Math.max(leftHt, rightHt)+1;
    }

    public static int diameter(Node root) {
        if(root == null) {
            return 0;
        }
        
        int lDiam = diameter(root.left);
        int rDiam = diameter(root.right);
        int lh = height(root.left);
        int rh = height(root.right);
        int selfDiam = lh+rh+1;
        return Math.max(lDiam, Math.max(rDiam, selfDiam));
    }
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        tree.root = buildTree(tree.root, 5);
        buildTree(tree.root, 30);
        buildTree(tree.root, 20);
        buildTree(tree.root, 37);
        buildTree(tree.root, 56);
        buildTree(tree.root, 29);
        buildTree(tree.root, 22);
        buildTree(tree.root, 18);
        buildTree(tree.root, 16);
        buildTree(tree.root, 15);
        buildTree(tree.root, 12);
        buildTree(tree.root, 13);
        buildTree(tree.root, 11);
        buildTree(tree.root, 9);

        System.out.println("Preorder traversal:");
        preorder(root);

        System.out.println("\nInorder traversal:");
        inorder(root);

        System.out.println("\nPostorder traversal:");
        postorder(root);
        System.out.println();

        System.out.println("Height of Binary Tree is : " + height(root));
        System.out.println("Diameter of Binary tree is : " + diameter(root));
    }
}
