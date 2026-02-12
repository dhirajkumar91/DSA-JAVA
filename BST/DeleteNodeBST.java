package BST;

public class DeleteNodeBST {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    //to insert data in BST
    public static Node insert(Node root, int val) {
        if(root == null) {
            root = new Node(val);
            return root;
        }

        if(root.data > val) {
            //left subtree
            root.left = insert(root.left, val);
        }
        if(root.data < val) {
            //right subtree
            root.right = insert(root.right, val);
        }
        return root;
    }    

    public static void inorder(Node root) {
        if(root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    //Search in BST
    public static boolean search(Node root, int key) { //O(H)
        if(root == null) {
            return false;
        }

        if(root.data == key) {
            return true;
        }

        if(root.data > key) {
            return search(root.left, key);
        }

        else {
            return search(root.right, key);
        }
    }

    public static Node delete(Node root, int val) {
        if(root.data < val) {
            root.right = delete(root.right, val);
        }
        else if(root.data > val) {
            root.left = delete(root.left, val);
        }
        else { //voila
            //case 1 - if node to be deleted is leaf node
            if(root.left == null && root.right == null) {
                return null;
            }

            //case 2 - if node to be deleted has single node
            if(root.left == null) {
                return root.right;
            }
            else if(root.right == null) {
                return root.left;
            }

            //case 3 - if the node to be deleted has both children
            Node IS = findInorderSuccessor(root.right); //Inorder successor -> leftmost node in the right subtree
            root.data = IS.data; //replacing the value
            root.right = delete(root.right, IS.data); // IS -> Inorder Successor
        }
        return root;
    }

    public static Node findInorderSuccessor(Node root) {
        while(root.left != null) {
            root = root.left;
        }
        return root;
    }
    public static void main(String[] args) {
        int values[] = {8, 5, 3, 1, 4, 6, 10, 11, 14};
        Node root = null;

        for(int i=0; i<values.length; i++) {
            root = insert(root, values[i]);
        }

        inorder(root);
        System.out.println();

        root = delete(root, 5);
        System.out.println();

        inorder(root);
    }
}
