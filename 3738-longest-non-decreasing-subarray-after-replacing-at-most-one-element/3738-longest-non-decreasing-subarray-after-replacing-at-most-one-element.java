
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            left[i] = 1;
            right[i] = 1;
        }

        // Find non-decreasing lengths ending at each index
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Find non-decreasing lengths starting at each index
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 1;

        // Consider replacing one element
        for (int i = 0; i < n; i++) {

            // Replace current element and extend left
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Replace current element and extend right
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Join both sides through the replaced element
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans,
                    left[i - 1] + 1 + right[i + 1]);
            }
        }

        return Math.min(ans, n);
    }
}
