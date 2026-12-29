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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root==null) return ans;
        Stack<TreeNode> st = new Stack<>();
        Stack<Integer> s = new Stack<>();
        Stack<List<Integer>> path = new Stack<>();
        st.push(root);
        s.push(root.val);
        List<Integer> initial = new ArrayList<>();
        initial.add(root.val);
        path.push(initial);
        while(!st.isEmpty()){
            TreeNode curr = st.pop();
            int sum = s.pop();
            List<Integer> p = path.pop();
            if(curr.left==null && curr.right==null){
                if(sum==targetSum){
                     ans.add(p);
                }
            }
                if(curr.left!=null){
                    st.push(curr.left);
                    s.push(sum+curr.left.val);
                    List<Integer> temp = new ArrayList<>(p);
                    temp.add(curr.left.val);
                    path.push(temp);
                }
                if(curr.right!=null){
                    st.push(curr.right);
                    s.push(sum+curr.right.val);
                    List<Integer> temp = new ArrayList<>(p);
                    temp.add(curr.right.val);
                    path.push(temp);
                }
        }
        return ans;
    }
}