class Solution {
    private void solve(int col,char[][] board,List<List<String>> ans,int[] lr,int[] ud,int[] ld,int n){
        if(col == n){
            List<String> ds = new ArrayList<>();
            for(int i =0;i<n;i++){
                ds.add(new String(board[i]));
            }
            ans.add(ds);
            return;
        }
        for(int row =0;row < n;row++){
            if(lr[row]==0 && ud[row+col]==0 && ld[n-1+col-row]==0){
                board[row][col] = 'Q';
                lr[row]=1;
                ud[row+col]=1;
                ld[n-1+col-row] =1;
                solve(col+1,board,ans,lr,ud,ld,n);
                board[row][col] = '.';
                lr[row]=0;
                ud[row+col]=0;
                ld[n-1+col-row] =0;
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];
        int[] lr = new int[n];
        int[] ud = new int[2*n-1];
        int[] ld = new int[2*n-1];
        for(int i =0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        solve(0,board,ans,lr,ud,ld,n);
        return ans;
    }
}