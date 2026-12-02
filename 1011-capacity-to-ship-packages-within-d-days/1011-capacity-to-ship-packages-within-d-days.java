class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int min = Arrays.stream(weights).max().getAsInt();
        int max = Arrays.stream(weights).sum();
        int ans = max;
        while(min<=max){
            int mid = (max+min)/2;
            int da = 1;
            int curload = 0;
            for(int w:weights){
                if(curload+w>mid){
                    da+=1;
                    curload = 0;
                }
                curload +=w;
            }
            if(da<=days){
                ans = mid;
                max = mid - 1;
            }
            else{
                min = mid+1;
            }
        }
        return ans;
    }
}