class Solution {
    public int maxProduct(String[] words) {
        int count = words.length;
        int[] letters = new int[count];

        for (int i = 0; i < count; i++) {
            for (char ch : words[i].toCharArray()) {
                letters[i] |= 1 << (ch - 'a');
            }
        }

        int product = 0;
        for (int i = 0; i < count; i++) {
            for (int j = i + 1; j < count; j++) {
                if ((letters[i] & letters[j]) == 0) {
                    product = Math.max(product, words[i].length() * words[j].length());
                }
            }
        }

        return product;
    }
}