class Solution {
    public int reverse(int x) {
        int rev = 0;
        for (; x != 0; x /= 10) {
            int digit = x % 10;
            if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && digit > 7))
                return 0;

            if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && digit < -8))
                return 0;
            rev = rev * 10 + digit;
        }
        return rev;
    }
}