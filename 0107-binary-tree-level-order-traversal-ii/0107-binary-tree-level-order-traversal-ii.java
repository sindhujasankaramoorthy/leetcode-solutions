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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if(root == null) return res;
        
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()) {
            int size = q.size();
            List<Integer> l = new ArrayList<>();

            for(int i =0;i < size; i++) {
                TreeNode temp = q.poll();
                l.add(temp.val);

                if(temp.left != null)  q.add(temp.left);           
                if(temp.right != null) q.add(temp.right);
            }
            res.add(new ArrayList<>(l));
        }
        Collections.reverse(res);
        return res;
    }
}