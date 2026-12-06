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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {

        List<List<Integer>> result = new ArrayList<>();

        solve(root, targetSum, new ArrayList<>(), result);

        return result;
    }

    public void solve(TreeNode root, int targetSum,
                      List<Integer> path,
                      List<List<Integer>> result) {

        if (root == null) {
            return;
        }

        path.add(root.val);

        if (root.left == null && root.right == null) {

            int sum = 0;

            for (int num : path) {
                sum += num;
            }

            if (sum == targetSum) {
                result.add(path);
            }

            return;
        }

        solve(root.left, targetSum, new ArrayList<>(path), result);

        solve(root.right, targetSum, new ArrayList<>(path), result);
    }
}
