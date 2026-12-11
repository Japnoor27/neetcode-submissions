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
    int cnt=0;
    public int solve(TreeNode root,int max){
        if(root==null ) return cnt;
        if(root.val>=max) cnt++;
        max=Math.max(max,root.val);
        solve(root.left,max);
        solve(root.right,max);
        return cnt;
    }
    public int goodNodes(TreeNode root) {
        return solve(root,root.val);
    }
}
