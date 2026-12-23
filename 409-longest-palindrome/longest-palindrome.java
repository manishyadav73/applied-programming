class Solution {
    public int longestPalindrome(String s) {
       HashMap<Character,Integer>map=new HashMap<>();
       for(char ch:s.toCharArray()){
        map.put(ch,map.getOrDefault(ch,0)+1);
       } 
       int  count=0;
       boolean hasOdd=false;
       for(int n:map.values()){
        if(n%2==0){
            count+=n;
        }else{
            count+=(n-1);
            hasOdd=true;
        }
       }
       if(hasOdd){
        count+=1;
       }
       return  count;
    }
}