class Solution {
    public String mergeAlternately(String word1, String word2) {
        String res="";
        int  n=word1.length();
        int  m=word2.length();
        int left=0;
        int right=0;
        while(left<n||right<m){
         res+=word1.charAt(left);
         res+=word2.charAt(right);
         left++;
         right++;
         if(left==n){
            while(right<m){
                res+=word2.charAt(right);
                right++;
            }
            return res;
         }
        else if(right==m){
            while(left<n){
                res+=word1.charAt(left);
                left++;
            }
            return res;
         }
        }
        return res;
    }
}