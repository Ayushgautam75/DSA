import java.util.*;

class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[n];
        for (int[] rel : relations) {
            graph.get(rel[0] - 1).add(rel[1] - 1);
            indegree[rel[1] - 1]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        // --- Your exact code below ---
        int[] dp = new int[n];

        for (int i = 0; i < n; i++) {
            dp[i] = time[i];
        }

        while (!q.isEmpty()) {

            int node = q.poll();

            for (int next : graph.get(node)) {

                dp[next] = Math.max(
                    dp[next],
                    dp[node] + time[next]
                );

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.add(next);
                }
            }
        }

        int ans = 0;

        for (int x : dp) {
            ans = Math.max(ans, x);
        }

        return ans;
    }
}
