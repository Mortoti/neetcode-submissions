class Solution {
    public boolean isValidSudoku(char[][] board) {
        // Track seen values in rows, columns, and 3x3 sub-boxes
        boolean[][] rowSeen = new boolean[9][10];
        boolean[][] colSeen = new boolean[9][10];
        boolean[][] boxSeen = new boolean[9][10];
        
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                char c = board[row][col];
                if (c == '.') continue;
                
                int num = c - '0';
                int boxIndex = (row / 3) * 3 + (col / 3);
                
                // Check if this number has already been seen in the current row, column, or box
                if (rowSeen[row][num] || colSeen[col][num] || boxSeen[boxIndex][num]) {
                    return false;
                }
                
                // Mark this number as seen in the current row, column, and box
                rowSeen[row][num] = true;
                colSeen[col][num] = true;
                boxSeen[boxIndex][num] = true;
            }
        }
        
        return true;
    }
}