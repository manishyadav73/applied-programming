class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character>set=new HashSet<>();
        int left=0;
        int maxLen=0;
        int n=s.length();
        for(int i=0;i<n;i++){
            char first=s.charAt(i);
            while(set.contains(first)){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(first);
              maxLen=Math.max(maxLen,set.size());
        }
      
        return maxLen;
    }
}