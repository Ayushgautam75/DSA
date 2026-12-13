
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < numCourses; i++){
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];

        for(int[] pre : prerequisites){

            int a = pre[0];
            int b = pre[1];

            adj.get(b).add(a);

            indegree[a]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        for(int i = 0; i < numCourses; i++){
            if(indegree[i] == 0){
                queue.add(i);
            }
        }

        int count = 0;

        while(!queue.isEmpty()){

            int curr = queue.remove();

            count++;

            for(int next : adj.get(curr)){

                indegree[next]--;

                if(indegree[next] == 0){
                    queue.add(next);
                }
            }
        }

        return count == numCourses;
    }
}
