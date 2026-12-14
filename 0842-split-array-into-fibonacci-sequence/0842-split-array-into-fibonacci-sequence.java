class Solution {
    public List<Integer> splitIntoFibonacci(String num) {
        List<Integer> digit = new ArrayList<>();
        build(num, 0, digit);
        return digit;
    }

    private boolean build(String num, int start, List<Integer> digit) {
        if (start == num.length()) {
            return digit.size() >= 3;
        }

        int size = digit.size();
        long sum = -1;
        if (size >= 2) {
            sum = (long) digit.get(size - 1) + digit.get(size - 2);
        }

        long current = 0;
        for (int end = start; end < num.length(); end++) {
            current = current * 10 + (num.charAt(end) - '0');
            if (current > Integer.MAX_VALUE)
             break;

            if (sum == -1 || current == sum) {
                digit.add((int) current);
                if (build(num, end + 1, digit)) 
                return true;
                digit.remove(size);
            }

            if (current == 0) break;
        }
        return false;
    }
}