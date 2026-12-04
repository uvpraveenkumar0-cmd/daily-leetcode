class Solution {
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();

        // Only check up to n - m, as remaining characters won't fit needle
        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            
            // Compare characters of needle with the current window in haystack
            while (j < m && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }
            
            // If all m characters matched, return the starting index
            if (j == m) {
                return i;
            }
        }

        return -1;
    }
}