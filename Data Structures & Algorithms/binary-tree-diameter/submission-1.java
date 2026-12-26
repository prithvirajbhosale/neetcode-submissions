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
    int res = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return res;
    }

    int height(TreeNode node) {
        if (node == null) return 0;

        int lh = height(node.left);    // height of left
        int rh = height(node.right);   // height of right

        res = Math.max(res, lh + rh);  // best diameter so far

        return Math.max(lh, rh) + 1;   // height of this node
    }
}
