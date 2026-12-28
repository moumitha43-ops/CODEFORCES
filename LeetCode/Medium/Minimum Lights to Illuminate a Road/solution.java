class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int lit = 0;
        int bulbs = 0;
        int i = 0;

        while (i < n) {
            lit += diff[i];
            if (lit > 0) {
                i++;
            } else {
                // Place a bulb at min(n - 1, i + 1) to cover i, i + 1, and i + 2
                bulbs++;
                int next = Math.min(n, i + 3);
                while (i + 1 < next) {
                    i++;
                    lit += diff[i];
                }
                i++;
            }
        }

        return bulbs;
    }
}
