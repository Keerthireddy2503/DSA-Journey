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
    public int minimumOperations(TreeNode root) {
        if(root==null) return 0;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        int total = 0;
        while(!q.isEmpty()){
            int n = q.size();
            int arr[] = new int[n];
            int sorted[] = new int[n];
            Map<Integer,Integer> map = new HashMap<>();
            for(int i=0;i<n;i++){
                TreeNode curr = q.poll();
                arr[i]=curr.val;
                sorted[i]=curr.val;
                map.put(curr.val,i);
                if(curr.left!=null) q.offer(curr.left);
                if(curr.right!=null) q.offer(curr.right);
            }
            Arrays.sort(sorted);
            int count = 0;
            for(int i=0;i<n;i++){
                if(sorted[i]!=arr[i]){
                    count+=1;

                    int index = map.get(sorted[i]);
                    int temp = arr[i];
                    arr[i]=arr[index];
                    arr[index]=temp;

                    map.put(arr[i],i);
                    map.put(arr[index],index);
                }
            }
            total+=count;
        }
        return total;

    }
}