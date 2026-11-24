class Solution {
    public boolean isValidSudoku(char[][] board) {    
        int[] rows = new int[9];
        int[] cols = new int[9];
        int[] sections = new int[9];

        int n = board.length;

        for (int row = 0; row < n; row ++) {
            for (int col = 0; col < n; col ++) {
                if (board[row][col] == '.') continue;

                int val = board[row][col] - '0';
                int bin = 1 << (val - 1);
                int section = (row / 3) * 3 + (col / 3); 
                
                if ((rows[row] & bin) > 0 || (cols[col] & bin) > 0 || (sections[section] & bin) > 0) {
                    return false;
                } 

                rows[row] |= bin;
                cols[col] |= bin;
                sections[section] |= bin;
            }
        }

        return true;
    }
}
