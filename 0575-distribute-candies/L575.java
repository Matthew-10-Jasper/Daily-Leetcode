import java.util.HashSet;
import java.util.Set;

class Solution {
    public int distributeCandies(int[] candy) {
        Set<Integer> arr = new HashSet<>();
        for(int x:candy){
            arr.add(x);
        }
        int m = candy.length/2;
        int n = arr.size();
        return Math.min(m,n);
    }
}
