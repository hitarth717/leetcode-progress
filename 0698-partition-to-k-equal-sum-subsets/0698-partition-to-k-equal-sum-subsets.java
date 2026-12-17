class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        if (sum % k != 0) {
            return false;
        }

        int goal = sum / k;
        int n = nums.length;
        Arrays.sort(nums);

        if (nums[n - 1] > goal) {
            return false;
        }

        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int i = 0; i < (1 << n); i++) {
            if (dp[i] == -1) {
                continue;
            }

            for (int x = 0; x < n; x++) {
                if ((i & (1 << x)) != 0) {
                    continue;
                }

                if (dp[i] + nums[x] > goal) {
                    break;
                }

                dp[i | (1 << x)] = (dp[i] + nums[x]) % goal;
            }
        }

        return dp[(1 << n) - 1] == 0;
    }
}