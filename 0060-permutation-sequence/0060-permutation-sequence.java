
class Solution {
    public String getPermutation(int n, int k) {

        int[] fact = new int[n + 1];
        fact[0] = 1;

        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i;
        }

        int[] tree = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            update(tree, i, 1);
        }

        k--;

        StringBuilder ans = new StringBuilder();

        for (int i = n; i >= 1; i--) {

            int index = k / fact[i - 1] + 1;

            int num = find(tree, index);

            ans.append(num);

            update(tree, num, -1);

            k = k % fact[i - 1];
        }

        return ans.toString();
    }

    void update(int[] tree, int i, int val) {
        while (i < tree.length) {
            tree[i] += val;
            i += i & -i;
        }
    }

    int find(int[] tree, int k) {

        int index = 0;

        for (int i = 4; i >= 0; i--) {

            int next = index + (1 << i);

            if (next < tree.length && tree[next] < k) {
                index = next;
                k -= tree[next];
            }
        }

        return index + 1;
    }
}

