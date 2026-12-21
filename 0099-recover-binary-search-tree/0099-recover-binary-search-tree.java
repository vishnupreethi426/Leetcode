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
    TreeNode first = null;
    TreeNode second = null;
    TreeNode prev = null;

    public void recoverTree(TreeNode root) {

        TreeNode curr = root;

        while (curr != null) {

            if (curr.left == null) {

                check(curr);
                curr = curr.right;

            } else {

                TreeNode temp = curr.left;

                while (temp.right != null && temp.right != curr) {
                    temp = temp.right;
                }

                if (temp.right == null) {

                    temp.right = curr;
                    curr = curr.left;

                } else {

                    temp.right = null;

                    check(curr);
                    curr = curr.right;
                }
            }
        }

        int value = first.val;
        first.val = second.val;
        second.val = value;
    }

    public void check(TreeNode curr) {

        if (prev != null && prev.val > curr.val) {

            if (first == null) {
                first = prev;
            }

            second = curr;
        }

        prev = curr;
    }
}