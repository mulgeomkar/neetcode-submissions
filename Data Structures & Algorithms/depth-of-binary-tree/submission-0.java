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
    public int maxDepth(TreeNode root) {
        Queue<TreeNode>  elementsQueue = new LinkedList<>();
        if(root != null){
            elementsQueue.add(root);
        }

        int level =0;
        while(!elementsQueue.isEmpty()){
            int size = elementsQueue.size();

            for(int i=0;i<size;i++){
                TreeNode node = elementsQueue.poll();
                if(node.left != null){
                    elementsQueue.add(node.left);
                }
                 if(node.right != null){
                    elementsQueue.add(node.right);
                }
            }
            level++;
        }
        return level;
    }
}
