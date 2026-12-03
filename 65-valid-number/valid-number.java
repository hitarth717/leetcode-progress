class Solution {
    public boolean isNumber(String text) {
        boolean hasDigit = false;
        boolean hasDot = false;
        boolean hasExp = false;
        boolean expDigit = true;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isDigit(ch)) {
                hasDigit = true;
                expDigit = true;
            } else if (ch == '+' || ch == '-') {
                if (i > 0 && text.charAt(i - 1) != 'e' && text.charAt(i - 1) != 'E') {
                    return false;
                }
            } else if (ch == '.') {
                if (hasDot || hasExp) return false;
                hasDot = true;
            } else if (ch == 'e' || ch == 'E') {
                if (hasExp || !hasDigit) return false;
                hasExp = true;
                expDigit = false;
            } else {
                return false;
            }
        }

        return hasDigit && expDigit;
    }
}