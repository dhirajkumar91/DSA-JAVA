package DAA;

import java.util.*;

public class HuffmanCoding {

    // Huffman Tree Node
    static class HuffmanNode implements Comparable<HuffmanNode> {
        int data;     // frequency of the character
        char c;       // the character
        HuffmanNode left, right;

        // compareTo method for PriorityQueue ordering
        @Override
        public int compareTo(HuffmanNode node) {
            return this.data - node.data; // ascending order (min-heap)
        }
    }

    // Recursive function to print Huffman codes
    public static void printCodes(HuffmanNode root, String code) {
        // Base case: if leaf node, print character and its code
        if (root.left == null && root.right == null && Character.isLetter(root.c)) {
            System.out.println(root.c + " : " + code);
            return;
        }

        // Traverse left with '0'
        printCodes(root.left, code + "0");

        // Traverse right with '1'
        printCodes(root.right, code + "1");
    }

    public static void main(String[] args) {
        int n = 5;
        char[] chars = { 'A', 'B', 'C', 'D', 'E' };
        int[] freq = { 3, 5, 6, 4, 2 };

        // Priority queue (min-heap) — no need for a Comparator now
        PriorityQueue<HuffmanNode> q = new PriorityQueue<>();

        // Step 1: Create leaf nodes and add to queue
        for (int i = 0; i < n; i++) {
            HuffmanNode node = new HuffmanNode();
            node.c = chars[i];
            node.data = freq[i];
            node.left = null;
            node.right = null;
            q.add(node);
        }

        // Step 2: Build the Huffman Tree
        HuffmanNode root = null;
        while (q.size() > 1) {
            // Remove two smallest nodes
            HuffmanNode x = q.poll();
            HuffmanNode y = q.poll();

            // Create a new internal node
            HuffmanNode newNode = new HuffmanNode();
            newNode.data = x.data + y.data;
            newNode.c = '-'; // internal node marker
            newNode.left = x;
            newNode.right = y;

            root = newNode;
            q.add(newNode);
        }

        // Step 3: Print Huffman Codes
        System.out.println("Character | Huffman Code");
        System.out.println("------------------------");
        printCodes(root, "");
    }
}
