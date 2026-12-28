class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Calculate existing bulb coverage
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Greedy approach
        int count = 0;
        int active = 0;
        int extraCoverUntil = -1;

        for (int i = 0; i < n; i++) {

            active += diff[i];

            // If current position is not illuminated
            if (active == 0 && i > extraCoverUntil) {

                count++;

                // Additional bulb covers current position
                // and next two positions
                extraCoverUntil = Math.min(n - 1, i + 2);
            }
        }

        return count;
    }
}