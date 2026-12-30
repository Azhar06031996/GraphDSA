import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

public class TopologicalSortDFS {
    static int n=3;
    static Deque<Integer> q = new LinkedList<>();
    public static void main(String[] args) {
        int[][] adj = {{}, {0}, {0}, {0}};
        int[] visited = new int[n];
        Arrays.fill(visited,0);
        boolean isCycle = false;
        for(int i=0;i<n;i++){
            if(visited[i] == 0)
                if(dfs(i,visited,adj)){
                    isCycle=true;
                    break;
                }
        }
        if(!isCycle) {
            System.out.println(q);
            for(int i:visited)
                System.out.println("Visited status is : "+i);
        }
        else System.out.println("Not possible.");
    }
    public static boolean dfs(int node, int[] visited, int[][] adj){
        visited[node] = 1; // state 1 means currently exploring
        int[] nbrs = adj[node];
        for(int nbr:nbrs){
            if(visited[nbr] == 0){
                if(dfs(nbr,visited,adj))
                    return true;
            }
            else if(visited[nbr] == 1)
                return true;
        }
        visited[node]=2; // state 2 means successfully processed.
        q.addFirst(node);
        return false;
    }
}
