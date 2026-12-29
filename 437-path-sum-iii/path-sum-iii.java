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
    int count = 0;
    // public int pathSum(TreeNode root, int targetSum) {
    //      if(root==null) return 0;
    //      dfs(root,targetSum);
    //      pathSum(root.left,targetSum);
    //      pathSum(root.right,targetSum);
    //      return count;
    // }
    // void  dfs(TreeNode root,long sum){
    //     if(root==null) return;
    //     if(sum==root.val) count++;
    //     dfs(root.left,sum-root.val);
    //     dfs(root.right,sum-root.val);
    // }

    public int pathSum(TreeNode root,int targetSum){
        if(root==null) return 0;
        long sum = 0L;
        Map<Long,Integer> map = new HashMap<Long,Integer>();
        map.put(sum,1);
        dfs(root,sum,targetSum,map);
        return count;
    }
    public void dfs(TreeNode root,long sum,int targetSum,Map<Long,Integer> map){
        if(root==null) return;
        sum+=root.val;
        count+=map.getOrDefault(sum-targetSum,0);
        map.put(sum,map.getOrDefault(sum,0)+1);
        dfs(root.left,sum,targetSum,map);
        dfs(root.right,sum,targetSum,map);
        map.put(sum,map.get(sum)-1);
    }




        // if(root==null) return 0;
        // Stack<TreeNode> st = new Stack<>();
        // st.push(root);
        // int count = 0;
        // while(!st.isEmpty()){
        //     TreeNode start = st.pop();
        //     Stack<TreeNode> node = new Stack<>();
        //     Stack<Integer> sum = new Stack<>();
        //     node.push(start);
        //     sum.push(start.val);
        //     while(!node.isEmpty()){
        //         TreeNode curr = node.pop(); 
        //         int msum = sum.pop(); 
        //         if(msum==targetSum){
        //             count++;
        //         }
        //         if(curr.right!=null){
        //             node.push(curr.right);
        //             sum.push(msum+curr.right.val);
        //         } 
        //         if(curr.left!=null){
        //             node.push(curr.left);
        //             sum.push(msum+curr.left.val);
        //         }
        //     }
        //     if(start.left!=null){
        //         st.push(start.left);
        //     }
        //     if(start.right!=null){
        //         st.push(start.right);
        //     }
        // }
        // return count;

}