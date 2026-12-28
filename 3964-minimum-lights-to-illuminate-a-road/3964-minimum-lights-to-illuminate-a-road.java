class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] count = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int L = Math.max(0, i - lights[i]);
                int R = Math.min(n - 1, i + lights[i]);
                count[L]++;
                count[R + 1]--;
            }
        }
        boolean[] cov = new boolean[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += count[i];
            cov[i] = cur > 0;
        }
        int ans = 0;
        int i = 0;
        while (i < n) {
            if (cov[i]) {
                i++;
                continue;
            }
            int p = Math.min(n - 1, i + 1);
            ans++;
            int r = Math.min(n - 1, p + 1);
            i = r + 1;
        }
        return ans;
    }
}