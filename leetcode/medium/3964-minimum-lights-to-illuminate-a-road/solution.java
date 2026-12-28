
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] visible = new boolean[n];

        // Mark positions illuminated by existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                for (int j = left; j <= right; j++) {
                    visible[j] = true;
                }
            }
        }

        int count = 0;
        int i = 0;

        // Install additional bulbs wherever needed
        while (i < n) {
            if (visible[i]) {
                i++;
            } else {
                count++;

                // New bulb illuminates i, i+1, and i+2
                i += 3;
            }
        }

        return count;
    }
}
