class Solution {
    public int check(int[][] bs,int m,int n){
        int o=0,z=0;
        for(int i=m-1;i<=m+1;i++){
            for(int j=n-1;j<=n+1;j++){
                if(m==i && n==j){
                    continue;
                }
                if(i>=0 && i<bs.length && j>=0 && j<bs[0].length){
                    if(bs[i][j]%2==1){
                        o+=1;
                    }
                    else{
                        z+=1;
                    }
                }
            }
        }
        if(bs[m][n]==0 && o==3){
            return 2;
        }
        else if(bs[m][n]==1 && (o==2 || o==3)){
            return 1;
        }
        else if(bs[m][n]==1){
            return 3;
        }
        else{
            return 0;
        }
    }
    public void gameOfLife(int[][] board) {
        int m = board.length;
        int n = board[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                board[i][j]=check(board,i,j);
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]==1 || board[i][j]==2){
                    board[i][j]=1;
                }
                else{
                    board[i][j]=0;
                }
            }
        }
    }
}