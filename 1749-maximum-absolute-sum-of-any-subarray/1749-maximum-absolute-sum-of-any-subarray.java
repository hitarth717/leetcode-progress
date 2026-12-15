class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int Max = 0, Min = 0, ans = 0;
        for (int x : nums) {
            Max = Math.max(0, Max + x);
            Min = Math.min(0, Min + x);
            ans = Math.max(ans, Math.max(Max, -Min));
        }
        return ans;
    }
}