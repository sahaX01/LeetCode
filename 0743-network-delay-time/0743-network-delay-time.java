class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int dist[][] = new int[n][n];

        for (int idx = 0; idx < n; idx++) {
            Arrays.fill(dist[idx], Integer.MAX_VALUE);
            dist[idx][idx] = 0;
        }

        for (int edge[] : times) {
            int u = edge[0] - 1;
            int v = edge[1] - 1;
            int wt = edge[2];

            dist[u][v] = wt;
        }

        for (int via = 0; via < n; via++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (dist[i][via] != Integer.MAX_VALUE &&
                            dist[via][j] != Integer.MAX_VALUE) {

                        dist[i][j] = Math.min(
                                dist[i][j],
                                dist[i][via] + dist[via][j]);
                    }
                }
            }
        }

        int ans = Integer.MIN_VALUE;

        for (int j = 0; j < n; j++) {
            if (dist[k-1][j] == Integer.MAX_VALUE) {
                return -1;
            }

            ans = Math.max(ans, dist[k-1][j]);
        }

        return ans;
    }
}