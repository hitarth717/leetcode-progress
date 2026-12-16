class Solution {
    public int longestSubarray(int[] nums) {
        int a = nums.length;
        int[] left = new int[a];
        int[] right = new int[a];

        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        for (int i = 1; i < a; i++) {
            if (nums[i - 1] <= nums[i]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = a - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int current = 1;

        for (int i = 0; i < a; i++) {
            if (i > 0) {
                current = Math.max(current, left[i - 1] + 1);
            }

            if (i < a - 1) {
                current = Math.max(current, right[i + 1] + 1);
            }

            if (i > 0 && i < a - 1) {
                if (nums[i - 1] <= nums[i + 1]) {
                    current = Math.max(current, left[i - 1] + 1 + right[i + 1]);
                }
            }
        }

        return current;
    }
}