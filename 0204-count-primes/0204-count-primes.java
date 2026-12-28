class Solution {
    public int countPrimes(int n) {
        boolean[] composite = new boolean[n];
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i < n; i++) {
            if (!composite[i]) {
                primes.add(i);
            }
            for (int p : primes) {
                if (p > (n - 1) / i)
                    break;
                composite[i * p] = true;
                if (i % p == 0)
                    break;
            }
        }
        return primes.size();
    }
}