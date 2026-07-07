public class Sudoko {
    public static boolean isSafe(char[][] board,int row,int col,int num){
        for(int r = 0;r < board.length;r++){
            if(board[r][col] == (char)(num + '0')){
                return false;
            }
        }
        for(int c = 0;c < board.length;c++){
            if(board[row][c] == (char)(num + '0')){
                return false;
            }
        }
        int srow = (row / 3) * 3;
        int scol = (col / 3) * 3;
        for(int r = srow;r < srow + 3;r++){
            for(int c = scol;c < scol + 3;c++){
                if(board[r][c] == (char)(num + '0')){
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean helper(char[][] board,int row,int col){
        if(row == board.length){
            return true;
        }
        int nrow,ncol;
        if(col != board.length - 1){
            nrow = row;
            ncol = col + 1;
        }else{
            ncol = 0;
            nrow = row + 1;
        }
        if(board[row][col] != '.'){
            return helper(board, nrow, ncol);
        }
        for(int num = 1;num <= 9;num++){
            if(isSafe(board,row,col,num)){
                board[row][col] = (char)(num + '0');
                if(helper(board, nrow, ncol)){
                    return true;
                }
                board[row][col] = '.';
            }
        }
        return false;
    }
    public static void solveSudoko(char[][] board){
        helper(board,0,0);
    }
    public static void main(String[] args) {
        char[][] board = {
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},

            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},

            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };
        solveSudoko(board);
        for(int i = 0;i < board.length;i++){
            for(int j = 0;j < board.length;j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}