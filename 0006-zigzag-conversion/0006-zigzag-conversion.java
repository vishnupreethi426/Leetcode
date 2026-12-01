
class Solution {
    public String convert(String s, int numRows) {

        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        char[][] arr = new char[numRows][s.length()];

        int i = 0;
        int j = 0;
        int k = 0;

        while (k < s.length()) {

            // Move vertically down
            while (i < numRows && k < s.length()) {
                arr[i][j] = s.charAt(k);
                i++;
                k++;
            }

            i = numRows - 2;
            j++;

            // Move diagonally up
            while (i > 0 && k < s.length()) {
                arr[i][j] = s.charAt(k);
                i--;
                j++;
                k++;
            }
        }

        StringBuilder result = new StringBuilder();

        for (int a = 0; a < numRows; a++) {
            for (int b = 0; b < s.length(); b++) {
                if (arr[a][b] != '\0') {
                    result.append(arr[a][b]);
                }
            }
        }

        return result.toString();
    }
}
