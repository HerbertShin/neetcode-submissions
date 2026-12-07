class Solution {
    public boolean isValidSudoku(char[][] board) {
        // i/3 * 3 + j/3
        // 000000010 << num - 1
        // 1100 
        // 1000 &
        // 1 = exists 0 = inexistent 
        // 1100
        // 0010 |
        // 1110

        int[] rows = new int[9];
        int[] cols = new int[9];
        int[] boxes = new int[9];

        int rowSize = board.length;
        int colSize = board[0].length;

        for (int row = 0; row < rowSize; row ++) {
            for (int col = 0; col < colSize; col ++) {
                if (board[row][col] == '.') continue;

                int boxKey = row / 3 * 3 + col / 3;
                int bit = 1 << board[row][col] - 1;

                boolean boxesValid = (boxes[boxKey] & bit )== 0;
                boolean colValid = (cols[col] & bit) == 0;
                boolean rowValid = (rows[row] & bit) == 0;

                if (!boxesValid || !colValid || !rowValid) return false;

                boxes[boxKey] |= bit;
                rows[row] |= bit;
                cols[col] |= bit;
            }
        }

        return true;
    }
}
