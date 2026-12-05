class Solution {
    void preOrderTraversal(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("#");
            return;
        }

        sb.append("^").append(node.val);

        preOrderTraversal(node.left, sb);
        preOrderTraversal(node.right, sb);
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        StringBuilder fulltree = new StringBuilder();
        StringBuilder sub = new StringBuilder();

        preOrderTraversal(root, fulltree);
        preOrderTraversal(subRoot, sub);

        return fulltree.toString().contains(sub.toString());
    }
}