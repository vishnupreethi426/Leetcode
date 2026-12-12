
import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;

        long a = (long) nums[0] * nums[1];
        long b = (long) nums[n - 1] * nums[n - 2];
        long c = (long) nums[0] * nums[n - 1];

        long max = Math.max(Math.abs(a),
                   Math.max(Math.abs(b), Math.abs(c)));

        return max * 100000L;
    }
}

