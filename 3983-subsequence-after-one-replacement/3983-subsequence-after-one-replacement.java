
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        int j = 0;

        // Prefix matching
        for (int i = 0; i < n; i++) {

            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            left[i + 1] = j + 1;

            if (j < m) {
                j++;
            }
        }

        j = m - 1;
        right[n] = m;

        // Suffix matching
        for (int i = n - 1; i >= 0; i--) {

            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            right[i] = j;

            if (j >= 0) {
                j--;
            }
        }

        // Try replacing each character
        for (int i = 0; i < n; i++) {

            if (left[i] < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}


