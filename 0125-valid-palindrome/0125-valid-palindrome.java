class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]", "");
        s = s.toLowerCase();
        char[] arr = s.toCharArray();
        int i = 0, j = arr.length - 1;
        for (; i < j; i++, j--) {
            char ch = arr[i];
            arr[i] = arr[j];
            arr[j] = ch;
        }
        return s.equals(new String(arr));
    }
}