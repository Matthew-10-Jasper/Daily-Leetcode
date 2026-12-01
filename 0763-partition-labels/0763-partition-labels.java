class Solution {
    public List<Integer> partitionLabels(String s) {
        ArrayList<Integer> res = new ArrayList<>();
        int maxi = 0;
        int st=0;
        for(int i=0;i<s.length();i++){
            int ls = s.lastIndexOf(s.charAt(i));
            if (maxi < ls){
                maxi = ls; 
            }
            if(i==maxi){
                res.add(i-st+1);
                st=i+1;
                maxi = 0;
            }
        }
        return res;
    }
}