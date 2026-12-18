class Solution {
    public int maxArea(int[] height) {
        int l = 0;
        int e = height.length - 1;
        int max = 0;
        while (l < e) {
            int w = e - l;
            int h = Math.min(height[l], height[e]);
            int v = w * h;
            max = Math.max(max, v);
            if (height[l] > height[e]) {
                e--;
            } else {
                l++;
            }
        }
        return max;
    }
}