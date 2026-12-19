package binaryTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class RightSideView {
    public List<Integer> rightSideView(TreeNode root) {
        ArrayList<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode current = queue.poll();
                if (current != null) {
                    if (i == size - 1) {
                        result.add(current.val);
                    }
                    if (current.left != null) {
                        queue.offer(current.left);
                    }
                    if (current.right != null) {
                        queue.offer(current.right);
                    }
                }
            }
        }

        return result;
    }

    /*
     *  variant question: given the root of the binary tree, imagine yourself standing on the right side of it and
     *  your best friend standing on the left side. both observers can see the tree from their respective sides.
     *  return the values of the nodes you can see both see, first from the left side (bottom to top) and then from the right side(top to bottom).
     *
     * */

    public List<Integer> bothSideView(TreeNode root) {
        ArrayList<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        List<Integer> leftSide = new ArrayList<>();
        List<Integer> rightSide = new ArrayList<>();

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode current = queue.poll();
                if (current != null) {
                    if (i == 0) {
                        leftSide.add(current.val);
                    }
                    if (i == size - 1) { // rightmost node
                        rightSide.add(current.val);
                    }
                    if (current.left != null) {
                        queue.offer(current.left);
                    }
                    if (current.right != null) {
                        queue.offer(current.right);
                    }
                }
            }
        }

        for (int i = leftSide.size() - 1; i >= 0; i--) {
            result.add(leftSide.get(i)); // add left side view from bottom to top
            // print the left side view with space

            System.out.printf("%-2d", leftSide.get(i));
        }
        for (int i = 1; i < rightSide.size(); i++) {
            result.add(rightSide.get(i)); // add right side view from top to bottom, skipping the root
            System.out.printf("%-2d", rightSide.get(i));
        }
        System.out.println();
        return result;
    }

    public static void main(String[] args) {
        RightSideView rightSideView = new RightSideView();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(4);

        List<Integer> view = rightSideView.rightSideView(root);
        System.out.println(view); // Output: [1, 3, 4]

        List<Integer> bothView = rightSideView.bothSideView(root);
        System.out.println(bothView); // Output: [5, 2, 1, 3, 4]
    }

    public static class LowestCommonAncestorOfBT {

        public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
            if (root == null || root == p || root == q) {
                return root;
            }

            TreeNode left = lowestCommonAncestor(root.left, p, q);
            TreeNode right = lowestCommonAncestor(root.right, p, q);

            if (left != null && right != null) {
                return root; // p and q found in different subtrees
            }
            return left != null ? left : right; // either one of them is found
        }

    }
}
