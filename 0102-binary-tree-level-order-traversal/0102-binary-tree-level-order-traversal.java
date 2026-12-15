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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> out = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        if(root==null) return out;
        q.offer(root);
        while(!q.isEmpty()){
        int n = q.size();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<n;i++){
            TreeNode first = q.poll();
            ans.add(first.val);
            if(first.left!=null) q.offer(first.left);
            if(first.right!=null) q.offer(first.right);
        }
        out.add(ans);
        }
        return out;
    }
}