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

    int idx = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        return solve(preorder, inorder, 0, inorder.length - 1);
    }

    public TreeNode solve(int[] pre, int[] in, int start, int end) {

        if (start > end) return null;

        // Root from preorder
        int val = pre[idx++];

        TreeNode root = new TreeNode(val);

        // Find root in inorder
        int pos = start;

        while (in[pos] != val) {
            pos++;
        }

        // Build left subtree
        root.left = solve(pre, in, start, pos - 1);

        // Build right subtree
        root.right = solve(pre, in, pos + 1, end);

        return root;
    }
}
