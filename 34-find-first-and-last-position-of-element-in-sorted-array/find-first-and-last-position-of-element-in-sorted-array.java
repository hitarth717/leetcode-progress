class Solution {
    public int[] searchRange(int[] nums, int target) {
        int firstPos = findBoundary(nums, target, true);
        if (firstPos == -1) {
            return new int[]{-1, -1};
        }

        int lastPos = findBoundary(nums, target, false);
        return new int[]{firstPos, lastPos};
    }

    private int findBoundary(int[] nums, int target, boolean lookLeft) {
        int left = 0;
        int right = nums.length - 1;
        int matchedSpot = -1;

        while (left <= right) {
            int center = left + (right - left) / 2;

            if (nums[center] == target) {
                matchedSpot = center;
                if (lookLeft) {
                    right = center - 1;
                } else {
                    left = center + 1;
                }
            } else if (nums[center] < target) {
                left = center + 1;
            } else {
                right = center - 1;
            }
        }

        return matchedSpot;
    }
}