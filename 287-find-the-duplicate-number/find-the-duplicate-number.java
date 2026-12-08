class Solution {
    public int findDuplicate(int[] nums) {
        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        int dist = nums[0];
        while (dist != slow) {
            dist = nums[dist];
            slow = nums[slow];
        }

        return dist;
    }
}