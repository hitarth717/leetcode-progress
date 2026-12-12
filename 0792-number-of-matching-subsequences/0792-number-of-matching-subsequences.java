class Solution {
    public int numMatchingSubseq(String s, String[] words) {
        List<int[]>[] bucket = new List[26];
        for (int i = 0; i < 26; i++) {
            bucket[i] = new ArrayList<>();
        }

        for (int i = 0; i < words.length; i++) {
            int first = words[i].charAt(0) - 'a';
            bucket[first].add(new int[]{i, 0});
        }

        int res = 0;

        for (char ch : s.toCharArray()) {
            int idx = ch - 'a';
            List<int[]> cur = bucket[idx];
            bucket[idx] = new ArrayList<>();

            for (int[] node : cur) {
                String w = words[node[0]];
                int next = ++node[1];

                if (next == w.length()) {
                    res++;
                } else {
                    int nextLetter = w.charAt(next) - 'a';
                    bucket[nextLetter].add(node);
                }
            }
        }

        return res;
    }
}