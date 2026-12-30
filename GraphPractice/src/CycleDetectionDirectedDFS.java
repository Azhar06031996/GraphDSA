import java.lang.reflect.Array;
import java.util.*;
public class CycleDetectionDirectedDFS {
    static int n=3;
    public static void main(String[] args) {
        List<List<Integer>> edges = new LinkedList<>();
        edges.add(Arrays.asList(0,1));
        edges.add(Arrays.asList(1,2));
        edges.add(Arrays.asList(2,2));
        // create adjacency list/map
        Map<Integer, List<Integer>> adj = new LinkedHashMap<>();
        edges.forEach(item ->{
            int key = item.get(0);
            int value = item.get(1);
            adj.putIfAbsent(key, new LinkedList<>());
            adj.get(key).add(value);
        });
        adj.forEach((key,value) ->{
            System.out.println(key+"------------"+value);
        });
        int[] visited = new int[n];
        int[] current = new int[n];
        Arrays.fill(visited,0);
        Arrays.fill(current,0);
        boolean res = isCycle(visited,adj,current);
        if(res)
            System.out.println("Cycle detected.");
        else System.out.println("Cycle not detected.");
    }
    public static boolean dfs(int node, int[] visited, Map<Integer, List<Integer>> adj, int[] current){
        visited[node]=1;current[node]=1;
        if(adj.get(node) != null) {
            for (int nbr : adj.get(node)) {
                if (visited[nbr] == 0) {
                    boolean res = dfs(nbr, visited, adj, current);
                    if (res)
                        return true;
                } else {
                    if (current[nbr] == 1)
                        return true;
                }
            }
        }
        current[node]=0;
        return false;
    }
    public static boolean isCycle(int[] visited, Map<Integer, List<Integer>> adj, int[] current){
        for(int i=0;i<n;i++){
            if(visited[i] == 0){
                boolean res = dfs(i,visited,adj,current);
                if(res)
                    return true;
            }
        }
        return false;
    }
}
