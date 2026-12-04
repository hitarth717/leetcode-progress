class Solution {
    Map<String, List<Integer>> m1 = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {
        if (m1.containsKey(expression)) return m1.get(expression);

        List<Integer> results = new ArrayList<>();

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (c == '+' || c == '-' || c == '*') {
                List<Integer> lefts = diffWaysToCompute(expression.substring(0, i));
                List<Integer> rights = diffWaysToCompute(expression.substring(i + 1));

                for (int left : lefts) {
                    for (int right : rights) {
                        if (c == '+') results.add(left + right);
                        else if (c == '-') results.add(left - right);
                        else results.add(left * right);
                    }
                }
            }
        }

        if (results.isEmpty()) {
            results.add(Integer.parseInt(expression));
        }

        m1.put(expression, results);
        return results;
    }
}