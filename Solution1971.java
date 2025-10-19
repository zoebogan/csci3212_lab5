/* Uses a while to continue traversal until a path is found
   Check for each edge is a vertex has been visited while updating the 
   array. If a visited vertex is the destination vertex then a valid path
   exists.

   Time complexity is O(n + E) because you traverse each vertex once 
   and iterate through the edges to updated visited vertices.
   Space complextiy is O(n + E), n for the visited nodes and E for the
   visited edges.
*/

public class Solution1971 {
    class Solution {
        public boolean validPath(int n, int[][] edges, int source, int destination) {
            if (edges.length == 0) return true;
            boolean[] visited = new boolean[n];
            boolean flag = true;
            visited[source] = true;
            while (flag) {
                flag = false;
                for (int[] edge : edges) {
                    if (visited[edge[0]] != visited[edge[1]]) {
                        visited[edge[0]] = true;
                        visited[edge[1]] = true;
                        flag = true;
                    }
                    if (visited[destination]) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
}