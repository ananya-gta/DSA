class Solution {
    public int maxArea(int[] height) {
        int l = 0, r = height.length - 1, maxA = 0;
        while (l < r) {
            int width = r - l;
            int length = Math.min(height[l], height[r]);
            int area = length * width;
            maxA = Math.max(maxA, area);
            if (height[l] < height[r]) l++;
            else r--;
        }
        return maxA;
    }
}