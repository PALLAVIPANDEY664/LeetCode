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
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<int[]> nodes = new ArrayList<>();
        collect(root, 0, 0, nodes);
	    nodes.sort((a, b) -> a[0] != b[0] ? a[0] - b[0]
	                       : a[1] != b[1] ? a[1] - b[1]
                       : a[2] - b[2]);
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i<nodes.size(); i++){
            if(i == 0 || nodes.get(i)[0] != nodes.get(i-1)[0]){
                res.add(new ArrayList<>());
            }
            res.get(res.size()-1).add(nodes.get(i)[2]);
        }
        return res;

    }
    private void collect(TreeNode n, int col, int row, List<int[]> nodes){
        if(n == null) return;
        nodes.add(new int[]{col, row, n.val});
        collect(n.left, col-1, row+1, nodes);
        collect(n.right, col+1, row+1, nodes);
    }
}