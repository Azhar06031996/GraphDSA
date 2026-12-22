import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
//Given a connected undirected graph containing V vertices represented by a 2-d adjacency list adj[][], where each adj[i] represents the list of vertices connected to
// vertex i. Perform a Depth First Search (DFS) traversal starting from vertex 0, visiting vertices from left to right as per the given adjacency list, and return a list
// containing the DFS traversal of the graph.
//
//Note: Do traverse in the same order as they are in the given adjacency list.
public class DFS {
    static List<Integer> ans = new LinkedList<>();
    public static void main(String[] args) {
        int n=5;
        List<List<Integer>> adj = new ArrayList<>();
        adj.add(Arrays.asList(1,2));
        adj.add(List.of(0,2));
        adj.add(Arrays.asList(0,1,3,4));
        adj.add(List.of(2));
        adj.add(List.of(2));

        int[] visited = new int[n];
        for(int i=0;i<n;i++){
            visited[i]=0;
        }
        dfs(0,adj,visited);
        for(int i=0;i<n;i++){
            if(visited[i]==0)
                dfs(i,adj,visited);
        }
        System.out.println(ans);
    }
    public static void dfs(int node, List<List<Integer>> adj, int[] visited){
        visited[node]=1;
        ans.add(node);
        for(int nbr : adj.get(node)){
            if(visited[nbr] == 0)
                dfs(nbr,adj,visited);
        }
    }
}
