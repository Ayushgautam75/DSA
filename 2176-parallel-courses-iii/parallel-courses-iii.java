import java.util.*;

class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {
        // 1. Initialize adjacency list and indegree array
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        int[] indegree = new int[n];

        // 2. Build the graph (converting 1-indexed courses to 0-indexed)
        for (int[] rel : relations) {
            int prev = rel[0] - 1;
            int next = rel[1] - 1;
            graph.get(prev).add(next);
            indegree[next]++;
        }

        // 3. Initialize DP array and add courses with 0 prerequisites to the queue
        int[] dp = new int[n];
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            dp[i] = time[i];
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        // 4. Process nodes in topological order
        while (!q.isEmpty()) {
            int node = q.poll();
            for (int next : graph.get(node)) {
                dp[next] = Math.max(dp[next], dp[node] + time[next]);
                indegree[next]--;
                if (indegree[next] == 0) {
                    q.add(next);
                }
            }
        }

        // 5. Find and return the maximum completion time
        int ans = 0;
        for (int x : dp) {
            ans = Math.max(ans, x);
        }
        return ans;
    }
}
