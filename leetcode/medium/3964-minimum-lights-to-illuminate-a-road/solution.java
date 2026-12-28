
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark existing bulb coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int active = 0;
        int count = 0;
        int extraRight = -1;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            // Already covered by an additional bulb
            if (i <= extraRight) {
                continue;
            }

            // Position is already illuminated
            if (active > 0) {
                continue;
            }

            // Install a bulb at i + 1 (or the last position)
            int pos = Math.min(i + 1, n - 1);
            count++;

            extraRight = Math.min(n - 1, pos + 1);
        }

        return count;
    }
}
