class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int res = 0;
        boolean hasOdd = false;

        for (int n : map.values()) {
            if (n % 2 == 0) {
                res += n;
            } else {
                res += (n - 1);
                hasOdd = true;
            }
        }

        if (hasOdd) {
            res += 1;
        }

        return res;
    }
}
