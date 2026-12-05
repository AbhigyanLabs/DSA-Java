import java.util.List;

public final class TreeAlgorithmsTest {
    public static void main(String[] args) {
        TreeAlgorithms.TreeNode root = new TreeAlgorithms.TreeNode(4,
            new TreeAlgorithms.TreeNode(2, new TreeAlgorithms.TreeNode(1), new TreeAlgorithms.TreeNode(3)),
            new TreeAlgorithms.TreeNode(6, new TreeAlgorithms.TreeNode(5), new TreeAlgorithms.TreeNode(7)));
        check(TreeAlgorithms.maxDepth(root) == 3, "tree depth");
        check(TreeAlgorithms.isValidBst(root), "valid BST");
        check(TreeAlgorithms.inorderTraversal(root).equals(List.of(1, 2, 3, 4, 5, 6, 7)), "inorder traversal");
        check(TreeAlgorithms.levelOrder(root).equals(List.of(List.of(4), List.of(2, 6), List.of(1, 3, 5, 7))), "level order");
        check(!TreeAlgorithms.isValidBst(new TreeAlgorithms.TreeNode(5,
            new TreeAlgorithms.TreeNode(1), new TreeAlgorithms.TreeNode(4, new TreeAlgorithms.TreeNode(3), new TreeAlgorithms.TreeNode(6)))), "invalid BST");
        check(TreeAlgorithms.isValidBst(new TreeAlgorithms.TreeNode(Integer.MIN_VALUE)), "minimum integer is valid BST key");
        check(TreeAlgorithms.maxDepth(null) == 0 && TreeAlgorithms.levelOrder(null).isEmpty(), "empty tree");
        TreeAlgorithms.invert(root);
        check(TreeAlgorithms.inorderTraversal(root).equals(List.of(7, 6, 5, 4, 3, 2, 1)), "invert tree");
        System.out.println("All TreeAlgorithms tests passed.");
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}