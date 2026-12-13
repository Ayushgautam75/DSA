import java.util.*;

class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        
        int[] indegree = new int[n];
        for (int[] r : relations) {
            graph.get(r[0] - 1).add(r[1] - 1);
            indegree[r[1] - 1]++;
        }

        int[] dp = time.clone();
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) q.add(i);
        }

        int ans = 0;
        while (!q.isEmpty()) {
            int node = q.poll();
            ans = Math.max(ans, dp[node]);
            for (int next : graph.get(node)) {
                dp[next] = Math.max(dp[next], dp[node] + time[next]);
                if (--indegree[next] == 0) q.add(next);
            }
        }
        return ans;
    }
}
