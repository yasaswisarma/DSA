//Daily Question : 31/12/26
//1791. Find Center of Star Graph
//Approach:1.  create a HashMap to store the frequency of each node
//         2.  traverse the edges array and update the frequency of each node in the HashMap
//         3.  find the node with the maximum frequency in the HashMap, which will be the center of the star graph
//         4.  Time Complexity: O(n) as we are traversing the edges array once and performing constant time operations
//         5.  Space Complexity: O(n) as we are creating a HashMap




package Daily_Questions;
import java.util.HashMap;
import java.util.Collections;
import java.util.Scanner;

class Solution1791 {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<edges.length;i++){
            for (int j=0;j<edges[i].length;j++){
                map.put(edges[i][j],map.getOrDefault(edges[i][j],0)+1);
            }
        }
        int MaxValue = Collections.max(map.values());
        for(int MaxKey : map.keySet()){
            if(map.get(MaxKey)==MaxValue){
                return MaxKey;
            }
        }
        return 0;
    }
}

public class Problem1791 {
    public static void main(String[] args) {
        Solution1791 solution = new Solution1791();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of edges: ");
        int n = sc.nextInt();
        int[][] edges = new int[n][2];
        System.out.println("Enter the edges (two integers per edge):");
        for (int i = 0; i < n; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
        }
        int center = solution.findCenter(edges);
        System.out.println("The center of the star graph is: " + center);
        sc.close();
    }
}
