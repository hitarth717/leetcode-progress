
class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int avg = nums[nums.length / 2];
        int step = 0;
        for (int x : nums) 
        step += Math.abs(x - avg);
        return step;
    }
}