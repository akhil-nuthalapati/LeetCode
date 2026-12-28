class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark illuminated ranges
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Calculate prefix sum
        for (int i = 1; i < n; i++) {
            diff[i] += diff[i - 1];
        }

        // Greedy traversal
        int count = 0;
        int i = 0;

        while (i < n) {
            if (diff[i] == 0) {
                count++;
                i += 3;
            } else {
                i++;
            }
        }

        return count;
    }
}