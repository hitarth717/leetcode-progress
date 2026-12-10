class Solution {
    public int findPairs(int[] nums, int k) {
        if (k < 0) 
        return 0;

        Map<Integer, Integer> f = new HashMap<>();
        for (int a : nums) 
        f.merge(a, 1, Integer::sum);

        int count = 0;
        for (Map.Entry<Integer, Integer> e : f.entrySet()) {
            if (k == 0) {
                if (e.getValue() > 1) 
                count++;
            } else if (f.containsKey(e.getKey() + k)) {
                count++;
            }
        }
        return count;
    }
}