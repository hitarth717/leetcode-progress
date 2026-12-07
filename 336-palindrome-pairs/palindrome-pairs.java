class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < words.length; i++) map.put(words[i], i);

        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            for (int j = 0; j <= w.length(); j++) {
                String left = w.substring(0, j), right = w.substring(j);

                if (isPal(left)) {
                    Integer k = map.get(rev(right));
                    if (k != null && k != i) res.add(Arrays.asList(k, i));
                }
                if (!right.isEmpty() && isPal(right)) {
                    Integer k = map.get(rev(left));
                    if (k != null && k != i) res.add(Arrays.asList(i, k));
                }
            }
        }
        return res;
    }

    private String rev(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    private boolean isPal(String s) {
        return s.equals(rev(s));
    }
}