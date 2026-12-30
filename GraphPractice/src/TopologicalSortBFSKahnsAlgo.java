import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

//There is no starting point in topological order, so calculate indegree of all elements first
//then start with elements having indegree as 0.
public class TopologicalSortBFSKahnsAlgo {
    static int n = 6;

    public static void main(String[] args) {
        int[][] adj = {{}, {3}, {3}, {}, {1,0}, {0,2}};
        int[] indegree = new int[n];
        Arrays.fill(indegree, 0);
        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new LinkedList<>();
        //calculate indegree for all elements.
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < adj[i].length; j++) {
                int ele = adj[i][j];
                indegree[ele] += 1;
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.println("Indegree of node : " + i + " is : " + indegree[i]);
        }
        //get 0 indegree elements
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0)
                q.add(i);
        }
        //real implementation
        while (!q.isEmpty()) {
            int f = q.peek();
            ans.add(q.poll());
            int[] nbr = adj[f];
            for (int i : nbr) {
                indegree[i]--;
                if(indegree[i] == 0)
                    q.add(i);
            }
        }
        System.out.println(ans);
        // Below can be used to identify a cycle in directed graph using BFS or Kahn's algo
        //If either size of ans is like n then no cycle exists.
        //Or if idegree[] has any element which is non-zero, then also we can say cycle exists.
        if(ans.size()==n)
            System.out.println("Topological is successful.");
        else System.out.println("Cycle exists.");
    }
}
