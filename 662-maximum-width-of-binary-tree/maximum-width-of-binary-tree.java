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
    public int widthOfBinaryTree(TreeNode root) {
        if(root == null) return 0;
        Queue <TreeNode> q = new LinkedList<>();
        Queue <Integer> idx = new LinkedList<>();
        q.offer(root);
        idx.offer(0);
        int best = 0;
        while(!q.isEmpty()){
            int size = q.size();
            int first = idx.peek();
            int last = 0;
            for(int i = 0; i< size; i++){
                TreeNode n = q.poll();
                last = idx.poll() - first;
                if(n.left != null) { q.offer(n.left); idx.offer(2*last +1);}
                if(n.right != null) { q.offer(n.right); idx.offer(2*last+2);}
            }
            best = Math.max(best, last+1);
        }
        return best;
    }
}