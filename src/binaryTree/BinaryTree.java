package binaryTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


public class BinaryTree {

    // Method to insert a new value in the binary tree
    public TreeNode insert(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);
        }
        if (val < root.val) {
            root.left = insert(root.left, val);
        } else if (val > root.val) {
            root.right = insert(root.right, val);
        }
        return root;
    }

    // Method to search for a value in the binary tree
    public boolean search(TreeNode root, int val) {
        if (root == null) {
            return false;
        }
        if (root.val == val) {
            return true;
        }
        return val < root.val ? search(root.left, val) : search(root.right, val);
    }

    // Method to traverse the binary tree in-order
    public void inOrderTraversal(TreeNode root) {
        if (root != null) {
            inOrderTraversal(root.left);
            System.out.print(root.val + " ");
            inOrderTraversal(root.right);
        }
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        TreeNode root = null;

        // Inserting values into the binary tree
        root = tree.insert(root, 5);
        root = tree.insert(root, 3);
        root = tree.insert(root, 7);
        root = tree.insert(root, 2);
        root = tree.insert(root, 4);
        root = tree.insert(root, 6);
        root = tree.insert(root, 8);

        // Searching for values in the binary tree
        System.out.println("Searching for 4: " + tree.search(root, 4)); // true
        System.out.println("Searching for 10: " + tree.search(root, 10)); // false

        // In-order traversal of the binary tree
        System.out.print("In-order Traversal: ");
        tree.inOrderTraversal(root); // Output: 2 3 4 5 6 7 8

        // construct a TreeNode using int[] input = [1,2,3,null,5,null,4]
        int[] input = {1, 2, 3, -1, 5, -1, 4}; // Using -1 to represent null
        TreeNode constructedRoot = constructTree(input, 0);

        System.out.print("\nConstructed Tree In-order Traversal: ");
        tree.inOrderTraversal(constructedRoot); // Output: 2 5 1 3 4


    }

    private static TreeNode constructTree(int[] input, int i) {
        if (i >= input.length || input[i] == -1) {
            return null; // Return null for -1 or out of bounds
        }
        TreeNode node = new TreeNode(input[i]);
        node.left = constructTree(input, 2 * i + 1); // Left child index
        node.right = constructTree(input, 2 * i + 2); // Right child index
        return node;
    }
}
