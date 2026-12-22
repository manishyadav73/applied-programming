class Solution {
    public int longestPalindrome(String s) {
        String m=s;
        HashSet<Character>set=new HashSet<>();
        for(char ch:m.toCharArray()){
            set.add(ch);

        }
        if(set.size()==1)return s.length();
        HashMap<Character,Integer>map=new HashMap<>();
        int res=0;
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);

        }

        int k=1;
        for(int n:map.values()){
            if(n>1){
            if(n%2==0){
                res+=n;
            }
            else{
                res+=(n-1);
            }
            }
           if (n % 2 == 1 && k > 0) {
    res += 1;
    k--;
}

        }
        return res;
    }
}