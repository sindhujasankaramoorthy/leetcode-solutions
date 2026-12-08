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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null) return false;
        
        Queue<TreeNode> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();

        q1.offer(root);
        q2.offer(root.val);

        while(!q1.isEmpty()) {
            TreeNode temp = q1.poll();
            int sum = q2.poll();

            if(temp.left == null && temp.right == null) {
                if(sum == targetSum) return true;
            }

            if(temp.left != null) {
                q1.offer(temp.left);
                q2.offer(sum + temp.left.val);
            }

            if(temp.right != null) {
                q1.offer(temp.right);
                q2.offer(sum + temp.right.val);
            }
        }
        return false;
    }
}