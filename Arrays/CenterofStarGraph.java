/*Question : There is an undirected star graph consisting of n nodes labeled from 1 to n. A star graph is a graph where there is one center node and exactly n - 1 edges that connect the center node with every other node.
You are given a 2D integer array edges where each edges[i] = [ui, vi] indicates that there is an edge between the nodes ui and vi. Return the center of the given star graph.

Constraints:
    * 3 <= n <= 105
    * edges.length == n - 1
    * edges[i].length == 2
    * 1 <= ui, vi <= n
    * ui != vi
    * The given edges represent a valid star graph.*/
//Time Complexity : O(1) 
//Space Complexity : O(1)
package Arrays;

public class CenterofStarGraph {
    public static int findCenter(int[][] edges) {
        int center = edges[0][0];
        int temp = edges[0][1];

        if (center != edges[1][0] && center != edges[1][1]) {
            return temp;
        }
        return center;
    }

    public static void main(String[] args) {
        int[][] edges = new int[][] { { 1, 2 }, { 2, 3 }, { 4, 2 } };
        System.out.println(findCenter(edges)); // Output : 2

        edges = new int[][] { { 1, 2 }, { 5, 1 }, { 1, 3 }, { 1, 4 } };
        System.out.println(findCenter(edges)); // Output : 1
    }
}
