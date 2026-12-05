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
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        if (root == null) return res;
        q.add(root);
        int lvl = 0;

        while(!q.isEmpty()) {
            int size = q.size();
            ArrayList<Integer> l = new ArrayList<>();
            lvl++;

            for(int i =0; i< size; i++) {
                TreeNode node = q.poll();
                l.add(node.val);

                if(node.left != null) q.add(node.left);
                if(node.right != null) q.add(node.right);
            }
            if(lvl % 2 == 0){
                Collections.reverse(l);
            } 
            res.add(new ArrayList<>(l));
        }
        return res;
    }
}