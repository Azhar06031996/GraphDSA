import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class CycleDetectionUndirectedBFS {
    static Queue<Integer> q = new LinkedList<Integer>();
    public static void main(String[] args) {
        int n=4;
        List<List<Integer>> adj = new LinkedList<>();
        adj.add(Arrays.asList(1,2));
        adj.add(Arrays.asList(0,2));
        adj.add(Arrays.asList(0,1,3));
        adj.add(Arrays.asList(2));
        int[] visited = new int[n];
        int[] parent = new int[n];
        Arrays.fill(visited,0);
        Arrays.fill(parent,-1);
        boolean ans = bfs(0,adj,visited,parent,n);
        System.out.println("Is cycle detected for undirected graph using bfs : "+ans);
    }

    public static boolean bfs(int node, List<List<Integer>> adj, int[] visited, int[] parent, int n){
        q.add(node);
        visited[node] = 1;
        while(!q.isEmpty()){
            int front = q.peek();
            q.poll();
            for(int nbr:adj.get(front)){
                if(visited[nbr] == 0){
                    visited[nbr]=1;
                    q.add(nbr);
                    parent[nbr] = front;
                }
                else{
                    if(parent[front] !=nbr)
                        return true;
                }
            }
        }
        return false;
    }
}
