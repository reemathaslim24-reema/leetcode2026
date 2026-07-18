class Solution {

    public int minSpeedOnTime(int[] dist, double hour) {

        int left = 1;
        int right = 10000000;
        int ans = -1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (canReach(dist, hour, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }

    public boolean canReach(int[] dist, double hour, int speed) {

        double time = 0;

        // First n-1 trains
        for (int i = 0; i < dist.length - 1; i++) {
            time += Math.ceil((double) dist[i] / speed);
        }

        // Last train
        time += (double) dist[dist.length - 1] / speed;

        return time <= hour;
    }
}