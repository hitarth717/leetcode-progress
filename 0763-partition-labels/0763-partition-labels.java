class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] previous = new int[26];
        for (int i = 0; i < s.length(); i++) {
            previous[s.charAt(i) - 'a'] = i;
        }

        List<Integer> finals = new ArrayList<>();
        int begin = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {
            int letter = s.charAt(i) - 'a';

            if (previous[letter] > end) {
                end = previous[letter];
            }

            if (i == end) {
                int length = end - begin + 1;
                finals.add(length);
                begin = i + 1;
            }
        }
        return finals;
    }
}