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
    private int maxSum;
    public int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE;
        gain(root);
        return maxSum;
    }

    private int gain(TreeNode node){
        if(node == null){
            return 0;
        }

        int leftGain = gain(node.left);
        int rightGain = gain(node.right);

        if(leftGain < 0){
            leftGain = 0;
        }
        if(rightGain < 0){
            rightGain = 0;
        }

        int bendhere = node.val + leftGain + rightGain;
        if(bendhere > maxSum){
            maxSum = bendhere;
        }

        if(leftGain > rightGain){
            return node.val + leftGain;
        } else {
            return node.val + rightGain;
        }
    }
}
