class Solution {

    public int minMoves(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int smallest = nums[0];
        for (int value : nums) {
            if (value < smallest) {
                smallest = value;
            }
        }

        long moves = 0;
        for (int value : nums) {
            moves += (long) value - smallest;
        }

        return (int) moves;
    }
}