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
    public TreeNode lca(TreeNode root,TreeNode p,TreeNode q){
        if(root==null)return null;
        if(root==p || root==q)return root;
        TreeNode left=lca(root.left,p,q);
        TreeNode right=lca(root.right,p,q);
        if(left!=null && right!=null)return root;
        return left!=null?left:right;
    }
    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        Queue<TreeNode> q=new LinkedList<>();
        List<TreeNode> li=new ArrayList<>();
        q.offer(root);
        li.add(root);
        while(!q.isEmpty()){
            int n=q.size();
            li=new ArrayList<>();
            for(int i=0;i<n;i++){
                TreeNode cur=q.poll();
                li.add(cur);
                if(cur.left!=null)q.offer(cur.left);
                if(cur.right!=null) q.offer(cur.right);
            }
        }
        TreeNode ans=li.get(0);
        for(int i=1;i<li.size();i++){
            ans=lca(root,ans,li.get(i));
        }
        return ans;
    }
}