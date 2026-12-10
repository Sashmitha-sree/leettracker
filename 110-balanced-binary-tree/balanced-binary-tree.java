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
    public boolean isBalanced(TreeNode root) {
       
        if(root==null){
            return true;
        }

        if(Math.abs(height(root.left)-height(root.right)) >1){
            return false;
        }

        return isBalanced(root.left) && isBalanced(root.right);
	}

    public int height(TreeNode root){
        if(root == null) return 0;

        return 1+Math.max(height(root.right),height(root.left));
    }
    public int leftheight(TreeNode root){
        if(root==null){
            return 0;
        }
        return 1+leftheight(root.left);
    }
    public int rightheight(TreeNode root){
        if(root==null){
            return 0;
        }
        return 1+rightheight(root.right);
    }
}