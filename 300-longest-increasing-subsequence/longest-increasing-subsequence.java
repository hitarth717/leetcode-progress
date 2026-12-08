 class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] smallestTail = new int[nums.length];
        int length = 0;

        for (int number : nums) {
            int low = 0;
            int high = length;

            while (low < high) {
                int middle = (low + high) >>> 1;
                if (smallestTail[middle] < number) {
                    low = middle + 1;
                } else {
                    high = middle;
                }
            }

            smallestTail[low] = number;
            if (low == length) length++;
        }

        return length;
    }
}