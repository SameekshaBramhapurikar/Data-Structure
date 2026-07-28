class Solution {

    private void solve(int col,char [][]board,List<List<String>> ans,int[]leftRow,int[] UpperDiagonal,int[]lowerDiagonal,int n)
    {
        if(col == n)
        {
            ans.add(construct(board));
            return;
        }
        for(int row=0;row < n;row++)
        {
            if(leftRow[row]==0 && lowerDiagonal[row+col]==0 && UpperDiagonal[(n-1) + (col-row)]==0 )
            {
                board[row][col]='Q';
                leftRow[row]=1;
                lowerDiagonal[row+col]=1;
                UpperDiagonal[(n-1) + (col-row)]=1;
                solve(col+1,board,ans,leftRow,UpperDiagonal,lowerDiagonal,n);
                board[row][col]='.';
                leftRow[row]=0;
                lowerDiagonal[row+col]=0;
                UpperDiagonal[(n-1) + (col-row)]=0;


            }
        }
    }
    private List<String>construct(char[][]board)
    {
        List<String> temp= new ArrayList<>();
        for(int i=0;i<board.length;i++)
        {
            temp.add(new String(board[i]));
        }
        return temp;
    } 
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++)
        {
            Arrays.fill(board[i],'.');
        }
        int[] leftRow=new int[n];
        int[] UpperDiagonal=new int[2*n-1];
        int[] lowerDiagonal=new int[2*n-1];

        solve(0, board, ans,
              leftRow, UpperDiagonal, lowerDiagonal, n);

        return ans;
    }
}
