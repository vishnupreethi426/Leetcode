
class Solution {
    public int findUnsortedSubarray(int[] nums) {

        int n = nums.length;

        int max = nums[0];
        int min = nums[n - 1];

        int start = -1;
        int end = -1;

        // Find the right boundary
        for (int i = 0; i < n; i++) {

            if (nums[i] < max) {
                end = i;
            } else {
                max = nums[i];
            }
        }

        // Find the left boundary
        for (int i = n - 1; i >= 0; i--) {

            if (nums[i] > min) {
                start = i;
            } else {
                min = nums[i];
            }
        }

        if (start == -1) {
            return 0;
        }

        return end - start + 1;
    }
}
