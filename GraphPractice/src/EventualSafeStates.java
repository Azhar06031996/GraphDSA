import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class EventualSafeStates {
    static int n=4;
    public static void main(String[] args) {
        int[][] adj = {{}, {2}, {3}, {2}};
        int []current = new int[n];
        int[] visited = new int[n];
        List<Integer> res = new LinkedList<>();
        Arrays.fill(current,0);
        Arrays.fill(visited,0);
        for(int i=0;i<n;i++){
            if(visited[i] == 0)
                dfs(i,visited,current,adj);
        }
        for(int j=0;j<n;j++){
            if(current[j]==0)
                res.add(j);
        }
        System.out.println("Eventual safe state nodes are : "+res);
    }
    public static boolean dfs(int node, int[] visited, int[] current, int[][] adj){
        visited[node] = 1;
        current[node] = 1;
        for(int nbr:adj[node]){
            if(visited[nbr] == 0){
                boolean ans = dfs(nbr,visited, current, adj);
                if(ans)
                    return true;
            }
            else{
                if(current[nbr] == 1)
                    return true;
            }
        }
        current[node]=0;
        return false;
    }
}
