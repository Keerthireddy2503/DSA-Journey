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
class pair {
    TreeNode curr;
    int idx;
    pair(TreeNode curr, int idx) {
        this.curr = curr;
        this.idx = idx;
    }
}
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) return 0;
        Queue<pair> q = new LinkedList<>();
        q.offer(new pair(root, 0));
        int max = 0;
        while (!q.isEmpty()) {
            int levelsize = q.size();
            int levelstart = q.peek().idx;
            int first = 0;
            int last = 0;
            for (int i = 0; i < levelsize; i++) {
                pair p = q.poll();
                TreeNode curr = p.curr;
                int idx = p.idx - levelstart;
                if (i == 0) first = idx;
                if (i == levelsize - 1) last = idx;
                if (curr.left != null) {
                    q.offer(new pair(curr.left, 2 * idx));
                }
                if (curr.right != null) {
                    q.offer(new pair(curr.right, 2 * idx + 1));
                }
            }
            int width = last - first + 1;
            max = Math.max(max, width);
        }
        return max;
    }
}