class Solution {
    private static final Random ran = new Random();

    public int findKthLargest(int[] nums, int k) {
        int sortedRank = nums.length - k;
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int sampleIndex = left + ran.nextInt(right - left + 1);
            int chosenNum = nums[sampleIndex];

            int lessEnd = left;
            int current = left;
            int greaterStart = right;

            while (current <= greaterStart) {
                if (nums[current] < chosenNum) {
                    swap(nums, lessEnd, current);
                    lessEnd++;
                    current++;
                } else if (nums[current] > chosenNum) {
                    swap(nums, current, greaterStart);
                    greaterStart--;
                } else {
                    current++;
                }
            }

            if (sortedRank < lessEnd) {
                right = lessEnd - 1;
            } else if (sortedRank > greaterStart) {
                left = greaterStart + 1;
            } else {
                return chosenNum;
            }
        }

        return -1;
    }

    private void swap(int[] nums, int first, int second) {
        if (first == second) {
            return;
        }
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }
}