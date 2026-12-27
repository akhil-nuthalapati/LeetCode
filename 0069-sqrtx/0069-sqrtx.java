class Solution {
    public int mySqrt(int n) {
        if (n < 2) return n;
        int bits = 32 - Integer.numberOfLeadingZeros(n);
        long x = 1L << ((bits + 1) / 2);
        while (x * x > n) {
            x = (x + n / x) / 2;
        }
        return (int) x;
    }
}