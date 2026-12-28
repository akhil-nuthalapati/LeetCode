class Solution {
    private int[] pi, prime; // prime indices start at 1

    public int countPrimes(int n) {
        if (n <= 2) return 0;
        int x = n - 1;
        if (x < 64) {
            sieve(x);
            return pi[x];
        }

        int root = (int) Math.sqrt(x);
        int cube = (int) Math.cbrt(x);
        while ((long) cube * cube * cube > x) cube--;
        while ((long) (cube + 1) * (cube + 1) * (cube + 1) <= x) cube++;
        int y = 3 * cube / 2;
        int star = (int) Math.sqrt(x / y);
        sieve(x / y);
        int a = pi[y];

        // Phi0: odd square-free products m <= y.
        int[] mu = new int[y + 1];
        int[] least = new int[y + 1];
        mu[1] = 1;
        long phi0 = (x + 1L) / 2;
        for (int m = 3; m <= y; m += 2) {
            int j = 2;
            while (m % prime[j] != 0) j++;
            int p = least[m] = prime[j];
            if ((m / p) % p != 0) mu[m] = -mu[m / p];
            phi0 += (long) mu[m] * ((x / m + 1) / 2);
        }

        // Subtract pairs y < p <= q with p*q <= x.
        long B = 0, sigma = a - 1;
        for (int b = a + 1; b <= pi[root]; b++) {
            B += pi[x / prime[b]];
            sigma += b - 1;
        }

        // Special leaves where adding p first pushes m*p above y.
        long C = 0, D = 0;
        for (int b = 2; b <= pi[star]; b++) {
            int p = prime[b];
            for (int m = (y / p + 1) | 1; m <= y; m += 2) {
                if (mu[m] == 0 || least[m] <= p) continue;
                int v = x / (p * m);
                if (v < p * p) C -= (long) mu[m] * (pi[v] - b + 2);
                else D -= (long) mu[m] * phi(v, b - 1);
            }
        }

        // For p > star, m must be a single prime q > p.
        // Count 1 for every pair, then count the possible third primes.
        long A = 0;
        for (int b = pi[star] + 1; b <= a; b++) {
            int p = prime[b];
            sigma += a - b;
            if (p > cube) continue;

            int u = x / p;
            int h = pi[(int) Math.sqrt(u)];
            int l = Math.max(b, pi[u / y]);
            // q <= sqrt(u): count r >= p. For larger q, sum over r.
            for (int j = b + 1; j <= h; j++) {
                A += (j <= l ? 1L : 2L) * pi[u / prime[j]];
            }
            sigma += (long) (h - b) * (1 - b)
                   + (long) (l - b) * a + pi[u / p] - (long) (h - b + 1) * h;
        }
        return (int) (A - B + C + D + phi0 + sigma);
    }

    // Count integers in [1, v] divisible by none of the first b primes.
    private int phi(int v, int b) {
        if (b == 0) return v;
        if (v <= prime[b]) return v == 0 ? 0 : 1;
        if (b == 1) return (v + 1) / 2;
        if (v < prime[b] * prime[b]) return 1 + pi[v] - b;
        return phi(v, b - 1) - phi(v / prime[b], b - 1);
    }

    private void sieve(int limit) {
        pi = new int[limit + 1];
        prime = new int[limit + 1];
        boolean[] marked = new boolean[limit + 1];
        for (int i = 2; i <= limit; i++) {
            pi[i] = pi[i - 1];
            if (marked[i]) continue;
            prime[++pi[i]] = i;
            if (i <= limit / i)
                for (int j = i * i; j <= limit; j += i) marked[j] = true;
        }
    }
}
