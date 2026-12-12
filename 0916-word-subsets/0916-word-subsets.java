class Solution {
    public List<String> wordSubsets(String[] words1, String[] words2) {
        int[] ab = new int[26];

        for (String w : words2) {
            int[] cd = new int[26];
            for (char c : w.toCharArray()) {
                cd[c - 'a']++;
            }
            for (int i = 0; i < 26; i++) {
                ab[i] = Math.max(ab[i], cd[i]);
            }
        }

        List<String> ans = new ArrayList<>();

        for (String w : words1) {
            int[] ef = new int[26];
            for (char c : w.toCharArray()) {
                ef[c - 'a']++;
            }

            boolean ok = true;
            for (int i = 0; i < 26; i++) {
                if (ef[i] < ab[i]) {
                    ok = false;
                    break;
                }
            }

            if (ok) 
            ans.add(w);
        }

        return ans;
    }
}