class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        ArrayList<Integer> l = new ArrayList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                l.add(grid[i][j]);
            }
        }
        k= k%(l.size());
        while(k>0){
            int la = l.get(l.size()-1);
            for(int i=l.size()-1;i>0;i--){
                l.set(i,l.get(i-1));
            }
            l.set(0,la);
            k-=1;
        }
        List<List<Integer>> arr = new ArrayList<>();
        int n = grid[0].length;
        for(int i=0;i<l.size();i+=n){
            arr.add(new ArrayList<>(l.subList(i,i+n)));
        }
        return arr;
    }
}