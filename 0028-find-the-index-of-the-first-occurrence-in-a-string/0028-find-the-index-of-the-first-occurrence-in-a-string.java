class Solution {
    private void ComputeLps(String needle, int[] LPS, int m) {
        int len = 0;
        LPS[0] = 0;
        int i = 1;
        while (i < m) {
            if (needle.charAt(i) == needle.charAt(len)) {
                len++;
                LPS[i] = len;
                i++;
            }
            else {
                if (len != 0) {
                    len = LPS[len - 1];
                }
                else {
                    LPS[i] = 0;
                    i++;
                }
            }
        }
    }
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();
        if (m == 0) return 0;
        if (m > n) return -1;
        int i = 0, j = 0;
        int[] LPS = new int[m];
        ComputeLps(needle, LPS, m);
        while (i < n) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == m)
                    return i - j;
            }
            else {
                if (j != 0)
                    j = LPS[j - 1];
                else
                    i++;
            }
        }
        return -1;
    }
}