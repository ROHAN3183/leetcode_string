
class Solution {
    public int trap(int[] height) {
        int n = height.length;

        int leftMax = height[0];
        int rightMax = height[n - 1];

        int[] leftMaxHeight = new int[n];
        int[] rightMaxHeight = new int[n];

        leftMaxHeight[0] = leftMax;
        rightMaxHeight[n - 1] = rightMax;

        int waterTrapped = 0;

        for (int i = 1; i < n; i++) {
            leftMaxHeight[i] = Math.max(leftMax, height[i]);
            leftMax = leftMaxHeight[i];
        }

        for (int i = n - 2; i >= 0; i--) {
            rightMaxHeight[i] = Math.max(rightMax, height[i]);
            rightMax = rightMaxHeight[i];
        }

        for (int i = 0; i < n; i++) {
            waterTrapped += Math.min(leftMaxHeight[i], rightMaxHeight[i]) - height[i];
        }

        return waterTrapped;
    }
}
