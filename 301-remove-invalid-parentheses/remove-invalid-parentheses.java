class Solution {
    public List<String> removeInvalidParentheses(String s) {
        int open = 0, close = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') 
            open++;
            else if (c == ')') {
                if (open > 0) open--;
                else
                 close++;
            }
        }

        List<String> res = new ArrayList<>();
        solve(s, 0, open, close, res);
        return res;
    }

    private void solve(String s, int from, int open, int close, List<String> res) {
        if (open == 0 && close == 0) {
            if (valid(s)) res.add(s);
            return;
        }

        for (int i = from; i < s.length(); i++) {
            char c = s.charAt(i);
            if (i > from && c == s.charAt(i - 1)) 
            continue;

            String next = s.substring(0, i) + s.substring(i + 1);
            if (c == '(' && open > 0) 
            solve(next, i, open - 1, close, res);
            else if (c == ')' && close > 0) 
            solve(next, i, open, close - 1, res);
        }
    }

    private boolean valid(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == '(')
             count++;
            else if (c == ')' && --count < 0)
             return false;
        }
        return count == 0;
    }
}