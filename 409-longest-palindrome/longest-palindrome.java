class Solution {
    public int longestPalindrome(String s) {
        int[] counts = new int[128];
        for (char ch : s.toCharArray()) {
            counts[ch]++;
        }

        int res = 0;
        boolean hasOdd = false;

        for (int count : counts) {
            res += (count / 2) * 2; // Adds the largest even part
            if (count % 2 == 1) {
                hasOdd = true;
            }
        }

        return hasOdd ? res + 1 : res;
    }
}
