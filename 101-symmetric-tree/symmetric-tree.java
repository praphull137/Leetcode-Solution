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
//     public TreeNode dfs(TreeNode root){
//         if(root == null) return root;
//         TreeNode temp = root.left;
//         root.left = root.right;
//         root.right = temp;
//         dfs(root.left);
//         dfs(root.right);
//         return root;
//     }
    public boolean Symmetric(TreeNode root, TreeNode mirror) {
        if(root == null && mirror == null) return true;
        if(root == null || mirror == null) return false;
        if(root.val != mirror.val) return false;
        return Symmetric(root.left, mirror.right) && Symmetric(root.right, mirror.left);
    }
    public boolean isSymmetric(TreeNode root) {
        // TreeNode mirror = dfs(root);
        return Symmetric(root, root);
        
    }
}