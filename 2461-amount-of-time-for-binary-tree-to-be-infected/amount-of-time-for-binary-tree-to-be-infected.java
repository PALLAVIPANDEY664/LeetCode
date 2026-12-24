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
    public int amountOfTime(TreeNode root, int start) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        Link(root, parent);
        TreeNode s = search(root, start);

        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> seen = new HashSet<>();
        q.offer(s);
        seen.add(s);
        int time = -1;
        while(!q.isEmpty()){
            for(int i = q.size(); i>0; i--){
                TreeNode n = q.poll();
                for(TreeNode next: new TreeNode[]{n.left, n.right, parent.get(n)})
                    if(next != null && seen.add(next)) q.offer(next);
            }
            time++;
        }
        return time;
    }
    private TreeNode search(TreeNode n, int val){
        if(n==null || n.val == val) return n;
        TreeNode left = search(n.left, val);
        return left != null ? left : search(n.right, val);
    }

    private void Link(TreeNode n, Map<TreeNode, TreeNode> parent){
        if(n == null) return;
        if(n.left != null) parent.put(n.left, n);
        if(n.right != null) parent.put(n.right, n);
        Link(n.left, parent);
        Link(n.right, parent);
    }
}