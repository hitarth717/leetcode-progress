class Solution {
    public String findReplaceString(String s, int[] indices, String[] sources, String[] targets) {
        int[] switchAt = new int[s.length()];
        Arrays.fill(switchAt, -1);

        for (int i = 0; i < indices.length; i++) {
            if (s.startsWith(sources[i], indices[i])) {
                switchAt[indices[i]] = i;
            }
        }

        StringBuilder sb = new StringBuilder();
        int i = 0;

        while (i < s.length()) {
            int match = switchAt[i];

            if (match == -1) {
                sb.append(s.charAt(i));
                i++;
            } else {
                sb.append(targets[match]);
                i += sources[match].length();
            }
        }

        return sb.toString();
    }
}