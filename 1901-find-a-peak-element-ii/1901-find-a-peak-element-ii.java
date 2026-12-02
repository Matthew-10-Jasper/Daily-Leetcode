class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int max = 0;
        int[] a = new int[2];
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]>max){
                    max = mat[i][j];
                    a[0]=i;
                    a[1]=j;
                }
            }
        }
        return a;
    }
}