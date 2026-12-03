class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> arr = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            arr.add(nums[i]);
        }
        int mc = 0;
        for(int x:arr){
            if(arr.contains(x-1)){
                continue;
            }
            int y=x;
            while(arr.contains(y+1)){
                y++;
            }
            mc=Math.max(mc,y-x+1);
        }
        return mc;
    }
}