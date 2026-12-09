class Solution {
    public int[] singleNumber(int[] nums) {
        Arrays.sort(nums);

        int[] result = new int[2];
        int count = 0;
        int i = 0;

        while (i < nums.length) {
            if (i + 1 < nums.length && nums[i] == nums[i + 1]) {
                i += 2;
            } else {
                result[count++] = nums[i];
                i++;
            }
        }

        return result;
    }
}