/* Uses topological sort with a BFS approach. It builds a graph
   starts with no prerequisites (in-degree of 0) then process each
   node and reduce the in-degree of its neighbor node and add to the 
   queue. If you process all nodes return the order otherwise return
   an empty array.

   Time complexity is O(V + E) for the number of courses and prerequisites 
   that are visited once.
   Space complexity is O(V + E) for the adjacency graph and in-degree array.
*/

public class Solution210 {
    class Solution {
        public int[] findOrder(int numCourses, int[][] prerequisites) {
            List<List<Integer>> graph = new ArrayList<>();
            int[] inDegree = new int[numCourses];

            for (int i = 0; i < numCourses; i++) {
                graph.add(new ArrayList<>());
            }
            for (int[] edge : prerequisites) {
                int course = edge[0];
                int prereq = edge[1];
                graph.get(prereq).add(course);
                inDegree[course]++;
            }
            Queue<Integer> queue = new LinkedList<>();
            for (int i = 0; i < numCourses; i++) {
                if (inDegree[i] == 0) {
                    queue.offer(i);
                }
            }
            int[] order = new int[numCourses];
            int count = 0;
            while(!queue.isEmpty()) {
                int current = queue.poll();
                order[count++] = current;
                for (int neighbor : graph.get(current)) {
                    inDegree[neighbor]--;
                    if (inDegree[neighbor] == 0) {
                        queue.offer(neighbor);
                    }
                }
            }
            return count == numCourses ? order : new int[0];
        }
    }
}