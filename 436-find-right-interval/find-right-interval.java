import java.util.Arrays;

class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int n = intervals.length;
        int[][] starts = new int[n][2];
        
        for (int i = 0; i < n; i++) {
            starts[i][0] = intervals[i][0]; // start time
            starts[i][1] = i;               // original index
        }
        
        // Sort by start time ascending
        Arrays.sort(starts, (a, b) -> Integer.compare(a[0], b[0]));
        
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = binarySearch(starts, intervals[i][1]);
        }
        
        return result;
    }
    
    private int binarySearch(int[][] starts, int target) {
        int left = 0, right = starts.length - 1;
        int ans = -1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (starts[mid][0] >= target) {
                ans = starts[mid][1];
                right = mid - 1; // look for a smaller valid start time
            } else {
                left = mid + 1;
            }
        }
        
        return ans;
    }
}
