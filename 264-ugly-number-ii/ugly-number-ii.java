class Solution {
    public int nthUglyNumber(int n) {
        int[] u = new int[n];
        u[0] = 1;
        for (int i = 1, a = 0, b = 0, c = 0; i < n; i++) {
            u[i] = Math.min(u[a] * 2, Math.min(u[b] * 3, u[c] * 5));
            a += u[i] == u[a] * 2 ? 1 : 0;
            b += u[i] == u[b] * 3 ? 1 : 0;
            c += u[i] == u[c] * 5 ? 1 : 0;
        }
        return u[n - 1];
    }
}