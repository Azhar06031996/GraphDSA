import java.util.Arrays;

public class LongestCycleInGraph {
    static int count = 1;
    static int longest = Integer.MIN_VALUE;
    public static void main(String[] args) {
        int n=5;
        int[] edges = {3,3,4,2,3};
        int[] visited = new int[n];
        int[] current = new int[n];
        Arrays.fill(visited,0);
        Arrays.fill(current,-1);

        int ans = dfs(0,visited,current,edges,n);
        if(ans>0)
            System.out.println("Longest length is "+ans);
        else System.out.println("No cyclic path exists.");
    }

    public static int dfs(int node, int[] visited, int[] current, int[] edges, int n){
        visited[node] = 1;
        current[node] = count++;
            int nbr = edges[node];
            if(nbr != -1){
            if(visited[nbr] == 0){
                dfs(nbr,visited,current,edges,n);
            }
            else {
                longest = Math.max(longest,(current[node]-current[nbr])+1);
            }
            }

        current[node]=0;
        return longest;
    }
}
