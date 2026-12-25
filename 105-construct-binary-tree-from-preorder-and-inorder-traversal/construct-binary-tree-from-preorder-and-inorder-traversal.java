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
    private int preIndex = 0;
    private Map<Integer, Integer> map = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i = 0; i< inorder.length; i++){
            map.put(inorder[i], i);
        }
        return build(preorder, 0, inorder.length-1);
    }
    private TreeNode build(int[] preorder, int start, int end){
        if(start > end) return null;
        TreeNode root = new TreeNode (preorder[preIndex++]);
        int mid = map.get(root.val);
        root.left = build(preorder, start, mid -1);
        root.right = build(preorder, mid+1, end);
        return root;
    }
}