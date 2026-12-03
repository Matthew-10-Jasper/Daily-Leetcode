class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int r=0,c=0;
        int m=mat.length;
        int n=mat[0].length;
        int k = (m-1)+(n-1);
        int[] arr = new int[m*n];
        int l =0;
        for(int i=0;i<=k;i++){
            if(i%2==0){
                r = Math.min(i,m-1);
                c = i-r;
                while(r>=0 && c<n){
                    arr[l++]=mat[r][c];
                    r--;
                    c++;
                }
            }
            else{
                c = Math.min(i,n-1);
                r = i-c;
                while(c>=0 && r<m){
                    arr[l++]=mat[r][c];
                    r++;
                    c--;
                }
            }
        }
        return arr;
    }
}