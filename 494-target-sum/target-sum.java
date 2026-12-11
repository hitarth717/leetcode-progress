class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int a = nums.length;
        int total = 0;
        for (int index = 0; index < a; index++) 
        total += nums[index];

        int sum = total + target;
        if (sum < 0 || sum % 2 != 0)
         return 0;
        sum /= 2;

        int[] yz = new int[sum + 1];
        yz[0] = 1;

        for (int index = 0; index < a; index++) {
            int x = nums[index];
            for (int j = sum; j >= x; j--) {
                yz[j] += yz[j - x];
            }
        }

        return yz[sum];
    }
}