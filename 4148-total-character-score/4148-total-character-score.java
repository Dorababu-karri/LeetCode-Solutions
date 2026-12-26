class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int ch[]=new int[26];
        int ans=0;
        for(char chr:word.toCharArray()){
            ch[chr-'a']+=1;
            int idx=chars.indexOf(chr);
            if(idx!=-1 && limits[idx]>=ch[chr-'a']){
                ans++;
            }
        }
        return ans;
    }
}