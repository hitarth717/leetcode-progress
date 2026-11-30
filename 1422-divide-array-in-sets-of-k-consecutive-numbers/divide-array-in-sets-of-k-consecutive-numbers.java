class Solution {

    public boolean isPossibleDivide(int[] nums, int k) {
        if (nums.length % k != 0) {
            return false;
        }

        Map<Integer, Integer> counts = new HashMap<>();
        for (int num : nums) {
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }

        List<Integer> uniNums = new ArrayList<>(counts.keySet());
        Collections.sort(uniNums);

        for (int start : uniNums) {
            int groups = counts.get(start);
            if (groups == 0) {
                continue;
            }

            for (int next = start; next < start + k; next++) {
                int available = counts.getOrDefault(next, 0);
                if (available < groups) {
                    return false;
                }
                counts.put(next, available - groups);
            }
        }

        return true;
    }
}