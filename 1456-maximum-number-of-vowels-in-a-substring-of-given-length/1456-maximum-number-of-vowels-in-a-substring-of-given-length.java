class Solution {
    public boolean vowels(char c){
        return c=='a' || c=='e' || c=='i' || c=='o' || c=='u';
    }
    public int maxVowels(String s, int k) {
        int mc = 0;
        int c = 0;
        for(int i=0;i<k;i++){
            if(vowels(s.charAt(i))){
                c+=1;
            }
        }
        mc = c;
        for(int i=k;i<s.length()-k;i++){
            if(vowels(s.charAt(i-k))){
                c-=1;
            }
            if(vowels(s.charAt(i))){
                c+=1;
            }
            mc = Math.max(mc,c);
        }
        return mc;
    }
}