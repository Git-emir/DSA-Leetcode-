class Solution {
    public int maxArea(int[] height) {
        int maxarea = Integer.MIN_VALUE;
        int n = height.length;
        int left = 0;
        int right = n - 1;
        while (left < right) {
            int min = Math.min(height[left], height[right]);
            int dis = right - left;
            int area = min * dis;
            if (height[left] <= height[right]) {
                left++;
            } else if (height[right] <= height[left]) {
                right--;
            }
            maxarea = Math.max(maxarea, area);

        }
        return maxarea;
    }
}