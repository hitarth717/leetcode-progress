class Solution {

    public boolean checkEqualPartitions(int[] nums, long target) {
        return solve(nums, 0, target, target);
    }

    private boolean solve(int[] nums, int i, long a, long b) {
        if (i == nums.length) {
            return a == 1 && b == 1;
        }

        int x = nums[i];

        if (a % x == 0 && solve(nums, i + 1, a / x, b)) {
            return true;
        }

        return b % x == 0 && solve(nums, i + 1, a, b / x);
    }
}