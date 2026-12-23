import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class CycleDetectionUndirectedDFS {
    public static void main(String[] args) {
        int n=4;
        List<List<Integer>> adj = new LinkedList<>();
        adj.add(Arrays.asList(1));
        adj.add(Arrays.asList(0,2));
        adj.add(Arrays.asList(1,3));
        adj.add(Arrays.asList(2));
        int[] visited = new int[4];
        Arrays.fill(visited, 0);

        boolean ans = isCycle(0,adj,visited,-1,n);
        System.out.println("Is Cycle detected : "+ans);
    }

    public static boolean dfs(int node, List<List<Integer>> adj, int[] visited, int parent){
        visited[node] = 1;
        for(int nbr : adj.get(node)){
            if(visited[nbr] == 0){
                dfs(nbr,adj,visited,node);
            }
            else{
                if(nbr != parent)
                    return true;
            }
        }
        return false;
    }

    public static boolean isCycle(int node, List<List<Integer>> adj, int[] visited, int parent, int n){
        for(int i=0;i<n;i++){
            if(visited[i] == 0){
                boolean ans = dfs(i,adj,visited,-1);
                if(ans)
                    return true;
            }
        }
        return false;
    }
}
