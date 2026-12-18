class Solution {
    public int trap(int[] h) {
        int n = h.length;
        int[] pre = new int[n];
        int[] suf = new int[n];
        pre[0] = 0;
        for (int i = 1; i < n; i++) {
            pre[i] = Math.max(pre[i - 1], h[i - 1]);
        }
        suf[n - 1] = 0;
        for (int i = n - 2; i >= 0; i--) {
            suf[i] = Math.max(suf[i + 1], h[i + 1]);
        }
        int w = 0;
        for (int i = 0; i < n; i++) {
            w += Math.max(0, Math.min(pre[i], suf[i]) - h[i]);
        }
        return w;
    }
}