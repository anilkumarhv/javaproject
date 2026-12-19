package binaryTree;

public class LowestCommonAncestorOfBT {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        // If both sides return non-null → root is LCA
        if (left != null && right != null) {
            return root;
        }

        // Otherwise, return the non-null side
        return left != null ? left : right;
    }
}
