/* Uses topological sort with BFS approach. Creates a graph to
   represent the course dependencies and starts with an in-degree of 0
   so no prerequisites. Then uses a queue to process each course with a 
   topological sort to find a cycle. If no exist then return true

   Time complexity is O(V+E) where V is the numCourses and E is the length
   of the prerequisites array.
   Space complexity is O(V+E) for the adjacency list and in-degree array.
*/

public class Solution207 {
    class Solution {
        public boolean canFinish(int numCourses, int[][] prerequisites) {
            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < numCourses; i++) {
                adj.add(new ArrayList<>());
            }
            int[] inDegree = new int[numCourses];

            for (int[] e: prerequisites) {
                adj.get(e[1]).add(e[0]);
                inDegree[e[0]]++;
            }

            Queue<Integer> q = new LinkedList<>();
            for (int i = 0; i < numCourses; i++) {
                if (inDegree[i] == 0){
                    q.add(i);
                }
            }
            int count = 0;
            while (!q.isEmpty()) {
                count++;
                int node = q.poll();
                for (int i : adj.get(node)) {
                    inDegree[i]--;
                    if (inDegree[i] == 0) {
                        q.add(i);
                    }
                }
            }
            return count == numCourses;
        }
    }
}