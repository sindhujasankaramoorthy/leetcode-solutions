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
    int preIdx = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return construct(preorder, inorder, 0, inorder.length-1);
    }

    public TreeNode construct(int[] pre, int[] in, int st, int end) {
        if(st > end) return null;

        int val = pre[preIdx++];
        TreeNode root = new TreeNode(val);

        int inIdx = 0;
        for(int i = st; i<=end; i++) {
            if(in[i] == val) {
                inIdx = i; 
                break;
            }
        }

        root.left = construct(pre, in, st, inIdx-1);
        root.right = construct(pre, in , inIdx+1 , end);
        return root;
    }
}