import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class ReorderROutesToLeadToCity0 {
    static List<List<Integer>> connections = new LinkedList<>();
    static int res = 0;
    public static void main(String[] args) {
        int n=6;
        connections.add(Arrays.asList(0,1));
        connections.add(Arrays.asList(1,3));
        connections.add(Arrays.asList(2,3));
        connections.add(Arrays.asList(4,0));
        connections.add(Arrays.asList(4,5));
        List<List<Integer>> forward = new LinkedList<>(),reverse = new LinkedList<>();
        int[] visited = new int[6];
        Arrays.fill(visited,0);
        connections.forEach(item ->{
            int x = item.get(0);
            int y = item.get(1);
            forward.add(Arrays.asList(x,y));
            reverse.add(Arrays.asList(y,x));
        });
        dfs(0,forward,reverse,visited);
        System.out.println("Answer is : "+res);
    }

    public static void dfs(int node, List<List<Integer>> forward, List<List<Integer>> reverse, int[] visited){
        visited[node] = 1;
        for(int i=0;i<forward.size();i++){
            int nbr = forward.get(i).get(1);
            if(visited[nbr] == 0){
                res++;
                dfs(nbr, forward,reverse,visited);
            }
        }
        for(int i=0;i<reverse.size();i++){
            int nbr = reverse.get(i).get(1);
            if(visited[nbr] == 0)
                dfs(nbr,forward,reverse,visited);
        }
    }
}
