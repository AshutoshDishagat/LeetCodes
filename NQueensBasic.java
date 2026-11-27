public class NQueensBasic {

    

    public static boolean isSafe(char[][] board, int row,int col){
        for(int i=row-1; i>=0;i--){
            if(board[i][col] == 'Q'){
                return false;
            }
        }
        
        for(int i = row-1, j=col+1; i>=0 && j<board.length; i--,j++){
                 if(board[i][j] == 'Q'){
                    return false;
            }
        }

        for(int i = row-1, j=col-1; i>=0 && j>=0; i--,j--){
                 if(board[i][j] == 'Q'){
                    return false;
            }
        }
        return true;

    }    
    public static void nQueens(char[][] board, int row) {
        
        // Base case: a queen has been placed in every row
        if (row == board.length) {
            count++;  // Increment the count of solutions
            // printBoard(board);
            return;
        }

        // Column loop: try placing a queen in each column of the current row
        for (int col = 0; col < board.length; col++) {
            if(isSafe(board, row, col)){
                 board[row][col] = 'Q';      // 1. Place the queen
                 nQueens(board, row + 1);    // 2. Move to the next row
                 board[row][col] = '.';      // 3. Backtrack (remove the queen)
            }
           
        }
    }
     // Initialize the count variable

    public static void printBoard(char[][] board) {
         
        System.out.println("Solution " + (count) + ":");
    
    }

    // public static void printBoard(char[][] board) {
    //     System.out.println("---------");
    //     for (int i = 0; i < board.length; i++) {
    //         for (int j = 0; j < board.length; j++) {
    //             System.out.print(board[i][j] + " ");
    //         }
    //         System.out.println();
    //     }
    // }


    static int count = 0;
    public static void main(String[] args) {

        // int count = 0; // Initialize the count variable
        int n = 6; // Best size for a manual dry run (prints 4 boards)
        char[][] board = new char[n][n];

        // Initialize the board with '.'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        nQueens(board, 0);
        System.out.println("Total number of solutions: " + count);
    }
}