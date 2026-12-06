class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        int[] length = new int[n];
        int[] previous = new int[n];
        Arrays.fill(length, 1);
        Arrays.fill(previous, -1);

        int blength = 1;
        int bend = 0;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] % nums[j] == 0 && length[j] + 1 > length[i]) {
                    length[i] = length[j] + 1;
                    previous[i] = j;
                }
            }
            if (length[i] > blength) {
                blength = length[i];
                bend = i;
            }
        }

        List<Integer> s1 = new ArrayList<>();
        for (int i = bend; i != -1; i = previous[i]) {
            s1.add(nums[i]);
        }
        return s1;
    }
}