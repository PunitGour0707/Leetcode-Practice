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
    TreeNode first=null;
    TreeNode mid=null;
    TreeNode last=null;
    TreeNode prev=new TreeNode(Integer.MIN_VALUE);

    public void solver(TreeNode root){
           if(root==null) return ;
           solver(root.left);
           if(prev.val>root.val && first==null){
             first=prev;
             mid=root;
           }
           else if(prev.val>root.val && first!=null){
            last=root;
           }

           prev =root;
           solver(root.right);
    }
    public void recoverTree(TreeNode root) {
       solver(root);
       if(last!=null){
        int x=first.val;
        first.val=last.val;
        last.val=x;
       }
       if(last==null){
         int x=first.val;
        first.val=mid.val;
        mid.val=x;
       }
    }
}