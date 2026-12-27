class Solution {
    public boolean isValidSudoku(char[][] board) {
        return isValid(board);
    }
    private boolean isValid(char[][] board) {
        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                char c = board[i][j];
                if(c == '.') continue;
                for(int k = 0; k < 9; k++){
                    if(k != i && board[k][j] == c)
                        return false;
                    if(k != j && board[i][k] == c)
                        return false;
                    int row = 3*(i/3) + k/3;
                    int col = 3*(j/3) + k%3;
                    if((row != i || col != j) && board[row][col] == c)
                        return false;
                }
            }
        }
        return true;
    }
}