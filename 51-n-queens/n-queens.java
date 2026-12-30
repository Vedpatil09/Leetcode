class Solution {
     List<List<String>> answer = new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        

        
        char[][] board = new char[n][n];

       
        for (int row = 0; row < n; row++) {
            Arrays.fill(board[row], '.');
        }

      
        solve(0, board, n);

        return answer;
    }
    public void solve(int col,char[][]board,int n){
        if(col==n){
            List<String>boardCopy=new ArrayList<>();
            for(char[] rowValue:board){
                boardCopy.add(new String(rowValue));
            }    
            answer.add(boardCopy);
            return;
        }

        for(int row=0;row<n;row++){
            if(isSafe(row,col,board,n)){
                board[row][col]='Q';
                solve(col+1,board,n);
                board[row][col]='.';
            }
        }
    }
    public boolean isSafe(int row,int col,char[][]board,int n){
        int checkRow=row;
        int checkCol=col;
        while(checkRow>=0 && checkCol>=0){
            if(board[checkRow][checkCol]=='Q'){
                return false;

            }
            checkRow--;
            checkCol--;
        }

        checkRow=row;
        checkCol=col;
        while(checkCol>=0 ){
            if(board[checkRow][checkCol]=='Q'){
                return false;

            }
           
            checkCol--;
        }

        checkRow=row;
        checkCol=col;
        while(checkRow<n && checkCol>=0){
            if(board[checkRow][checkCol]=='Q'){
                return false;

            }
            checkRow++;
            checkCol--;
        }
        return true;
    }
}