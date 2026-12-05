/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution { 
    String preOrderTraversal(TreeNode node){
        if(node==null) return null;
        StringBuilder sp = new StringBuilder("^");
        sp.append(node.val);
        sp.append(preOrderTraversal(node.left));
        sp.append(preOrderTraversal(node.right));

        return sp.toString();
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        String fulltree = preOrderTraversal(root);
        String sub = preOrderTraversal(subRoot);

        return (fulltree.contains(sub));
    }
}
