// cspell:ignore Topo,indegree
//Topological sorting of a DAG
//Time Complexity: O(V + E)
//Space Complexity: O(V + E)
//approach: Kahn's Algorithm
//Steps:
//1. Calculate in-degree of all vertices
//2. Insert all vertices with in-degree 0 into a queue
//3. While queue is not empty:
//   a. Remove a vertex from queue
//   b. Add it to the topological order
//   c. Decrease in-degree of all its neighbors
//   d. If in-degree of any neighbor becomes 0, insert it into the queue
//   e. If topological order contains all vertices, return it; otherwise, graph has a cycle

import java.util.*;

class Solution{
    public int[] Topological(int n,int[][] edges){
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        for (int i = 0; i < edges.length; i++) {
            map.putIfAbsent(edges[i][0], new ArrayList<>());
            map.get(edges[i][0]).add(edges[i][1]);
        }
        HashMap<Integer,Integer> indegree = new HashMap<>();
        for(int i=0;i<n;i++){
            indegree.put(i,0);
        }
        for(int i=0;i<edges.length;i++){
            indegree.put(edges[i][1],indegree.getOrDefault(edges[i][1],0)+1);
        }
        Queue<Integer> q = new ArrayDeque<>();
        for(int key : indegree.keySet()){
            if(indegree.get(key)==0){
                q.offer(key);
            }
            }
        int[] arr = new int[n];
        int i=0;
        while(!q.isEmpty()){
            int key=q.poll();
            arr[i]=key;
            i++;
            if(map.containsKey(key)){
                ArrayList<Integer> x = map.get(key);
                for(int y : x){
                    indegree.put(y,indegree.get(y)-1);
                    if(indegree.get(y)==0){
                        q.offer(y);
                    }
                }
            }
        }
        return arr;
    }
}

public class TopoOrder {
    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of vertices: ");
        int n = sc.nextInt();
        System.out.print("Enter the number of edges: ");
        int m = sc.nextInt();
        int[][] edges = new int[m][2];
        System.out.println("Enter the edges (two integers per edge):");
        for (int i = 0; i < m; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
        }
        int[] topoOrder = solution.Topological(n, edges);
        System.out.println("Topological Order of the DAG:");
        for (int vertex : topoOrder) {
            System.out.print(vertex + " ");
        }
        sc.close();
    }
}
