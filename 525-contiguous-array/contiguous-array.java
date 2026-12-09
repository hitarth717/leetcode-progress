class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        int[] first = new int[2 * n + 1];
        int sum = n;
        int max = 0;

        for (int i = 0; i < n; i++) {
            sum += nums[i] == 1 ? 1 : -1;

            if (sum == n) {
                max = i + 1;
            } else if (first[sum] == 0) {
                first[sum] = i + 1;
            } else {
                max = Math.max(max, i + 1 - first[sum]);
            }
        }

        return max;
    }
}