class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> m1 = new HashMap<>();
        for (int num : nums) {
            m1.merge(num, 1, Integer::sum);
        }

        List<Integer>[] bcount = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> entry : m1.entrySet()) {
            int count = entry.getValue();
            if (bcount[count] == null) {
                bcount[count] = new ArrayList<>();
            }
            bcount[count].add(entry.getKey());
        }

        int[] answer = new int[k];
        int fill = 0;
        for (int count = bcount.length - 1; count > 0 && fill < k; count--) {
            if (bcount[count] == null) continue;
            for (int num : bcount[count]) {
                answer[fill++] = num;
                if (fill == k) break;
            }
        }
        return answer;
    }
}