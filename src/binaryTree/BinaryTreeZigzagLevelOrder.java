package binaryTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeZigzagLevelOrder {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        // This method will implement the zigzag level order traversal of a binary tree.
        // The implementation will use a queue to traverse the tree level by level,
        // and a boolean flag to determine the direction of traversal for each level.

        // Initialize an empty list to hold the result
        List<List<Integer>> result = new ArrayList<>();

        if (root == null) {
            return result; // Return empty list if root is null
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        boolean leftToRight = true; // Flag to indicate the direction of traversal

        while (!queue.isEmpty()) {
            int size = queue.size();
            LinkedList<Integer> currentLevel = new LinkedList<>();

            for (int i = 0; i < size; i++) {
                TreeNode currentNode = queue.poll();
                if (currentNode != null) {
                    if (leftToRight) {
                        currentLevel.addLast(currentNode.val); // Add value in normal order
                    } else {
                        currentLevel.addFirst(currentNode.val); // Add value in reverse order
                    }

                    if (currentNode.left != null) {
                        queue.offer(currentNode.left);
                    }
                    if (currentNode.right != null) {
                        queue.offer(currentNode.right);
                    }
                }
            }

            result.add(currentLevel); // Add the current level to the result
            leftToRight = !leftToRight; // Toggle the direction for the next level
        }

        return result; // Return the final zigzag level order traversal
    }

    public static void main(String[] args) {
        // Example usage of the BinaryTreeZigzagLevelOrder class
        BinaryTreeZigzagLevelOrder zigzag = new BinaryTreeZigzagLevelOrder();

        // Create a sample binary tree
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(6);

        // Perform zigzag level order traversal
        List<List<Integer>> result = zigzag.zigzagLevelOrder(root);

        // Print the result
        System.out.println(result); // Expected output: [[1], [3, 2], [4, 5, 6]]
    }
}
