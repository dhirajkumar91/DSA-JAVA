package BinaryTree;

import java.util.ArrayList;

public class LowestCommonAnces {
    static class Node {
        int data;
        Node left, right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static boolean getPath(Node root, int n, ArrayList<Node> path) {
        if(root == null) {
            return false;
        }

        path.add(root);

        if(root.data == n) {
            return true;
        }

        boolean foundLeft = getPath(root.left, n, path);
        boolean foundRight = getPath(root.right, n, path);

        if(foundLeft || foundRight) {
            return false;
        }

        path.remove(path.size()-1); //agar node lst and rst kahi nahi mila to us node ko path se delete kar denge
        return false;
    }

    public static Node lca(Node root, int n1, int n2) { //O(n)
        ArrayList<Node> path1 = new ArrayList<>(); //stores path from root to node n1
        ArrayList<Node> path2 = new ArrayList<>(); //stores path from root to node n2

        getPath(root, n1, path1);
        getPath(root, n2, path2);

        //last common ancestor from path1 and path2 will be the lowest common ancestor
        int i = 0;
        for(; i<path1.size() && i<path2.size(); i++) {
            if(path1.get(i) != path2.get(i)) {
                break;
            }
        }

        //last equal node will be found at (i-1th) index because i is the index where the nodes are different
        Node lca = path1.get(i-1);
        return lca;
    }

    //Approach 2
    public static Node lca2(Node root, int n1, int n2) {
        if(root == null) {
            return null;
        }
        if(root.data == n1 || root.data == n2) {
            return root; //root hi lca ho jayega
        }

        Node leftLca = lca2(root.left, n1, n2);
        Node rightLca = lca2(root.right, n1, n2);

        //if left se koi valid value aaye aur right se null aaye iska matlab n1 and n2 left mein exist karta hai
        if(rightLca == null) {
            return leftLca;
        }
        if(leftLca == null) {
            return rightLca; //agar leftLca se null aaye iska matlab n1 & n2 exist in rightLca
        }

        return root;
    }
    public static void main(String[] args) {
        /*
                        1
                       / \
                      2   3
                     / \  / \
                    4  5  6  7
        */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        int n1 = 4, n2 = 5;
        System.out.println(lca(root, n1, n2).data);
        // System.out.println(lca2(root, n1, n2).data);
    }
}
