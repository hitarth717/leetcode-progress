class Solution {
    private char[][] grid;
    private char[] target;
    private int totalRows, totalCols;

    private final int[] rowMove = {-1, 1, 0, 0};
    private final int[] colMove = {0, 0, -1, 1};

    public boolean exist(char[][] board, String word) {
        grid = board;
        totalRows = board.length;
        totalCols = board[0].length;

        if (word.length() > totalRows * totalCols) 
        return false;

        int[] lettersOnBoard = new int[128];
        for (char[] line : board) {
            for (char letter : line) lettersOnBoard[letter]++;
        }

        int[] lettersInWord = new int[128];
        for (char letter : word.toCharArray()) {
            lettersInWord[letter]++;
            if (lettersInWord[letter] > lettersOnBoard[letter])
             return false;
        }

        char first = word.charAt(0);
        char last = word.charAt(word.length() - 1);
        if (lettersOnBoard[first] > lettersOnBoard[last]) {
            word = new StringBuilder(word).reverse().toString();
        }
        target = word.toCharArray();

        for (int row = 0; row < totalRows; row++) {
            for (int col = 0; col < totalCols; col++) {
                if (findFrom(row, col, 0)) 
                return true;
            }
        }
        return false;
    }

    private boolean findFrom(int row, int col, int position) {
        if (grid[row][col] != target[position]) 
        return false;
        if (position == target.length - 1) 
        return true;

        char original = grid[row][col];
        grid[row][col] = '#';

        boolean found = false;
        for (int d = 0; d < 4; d++) {
            int nextRow = row + rowMove[d];
            int nextCol = col + colMove[d];

            boolean insideGrid = nextRow >= 0 && nextRow < totalRows
                              && nextCol >= 0 && nextCol < totalCols;

            if (insideGrid && findFrom(nextRow, nextCol, position + 1)) {
                found = true;
                break;
            }
        }

        grid[row][col] = original;
        return found;
    }
}