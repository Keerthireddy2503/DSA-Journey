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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        Deque<TreeNode> dq = new ArrayDeque<>();
        if(root==null) return ans;
        dq.offerLast(root);
        int level=1;
        while(!dq.isEmpty()){
            List<Integer> out = new ArrayList<>();
            int n = dq.size();
            for(int i=0;i<n;i++){
                if(level%2!=0){
                    TreeNode curr = dq.pollFirst();
                    out.add(curr.val);
                    if(curr.left!=null) dq.offerLast(curr.left);
                    if(curr.right!=null) dq.offerLast(curr.right);
                }
                else{
                    TreeNode curr = dq.pollLast();
                    out.add(curr.val);
                    if(curr.right!=null) dq.offerFirst(curr.right);
                    if(curr.left!=null) dq.offerFirst(curr.left);
                }
            }
            ans.add(out);
            level++;
        }
        return ans;
    }
}