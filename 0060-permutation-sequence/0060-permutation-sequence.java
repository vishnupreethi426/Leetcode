
class Solution {
    public String getPermutation(int n, int k) {

        ArrayList<Integer> list = new ArrayList<>();

        int fact = 1;

        for (int i = 1; i <= n; i++) {
            list.add(i);
        }

        for (int i = 1; i < n; i++) {
            fact = fact * i;
        }

        k = k - 1;

        String ans = "";

        while (list.size() > 0) {

            int index = k / fact;

            ans = ans + list.get(index);

            list.remove(index);

            k = k % fact;

            if (list.size() > 0) {
                fact = fact / list.size();
            }
        }

        return ans;
    }
}
