class Solution {
    public String longestPalindrome(String s) {
        String res="";
        int n=s.length();
        
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
            if(isPalindrome(s,i,j)){
                if(res.length()<(j-i+1)){
                    res=s.substring(i,j+1);
                }
            }
        }}
        return res;
    }
    private boolean isPalindrome(String s,int left,int right){
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

}