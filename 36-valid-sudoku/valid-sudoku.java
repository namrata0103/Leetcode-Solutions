class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] row = new boolean[9][9];
        boolean[][] col = new boolean[9][9];
        boolean[][] box = new boolean[9][9];
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i][j] == '.') continue;
                int ch = board[i][j] - '1';

                int boxNo = (i/3) * 3 + (j/3);
                if(row[i][ch] || col[j][ch] || box[boxNo][ch]){
                    return false;
                }
                row[i][ch] = true;
                col[j][ch] = true;
                box[boxNo][ch] = true;
            }
        }
        return true;
    }
}