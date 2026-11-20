import java.util.*;

public class BFS {
    public static void main(String[] args) {
        int n=7;
        int root = 0;
        List<List<Integer>> edgeList = new ArrayList<>();
        edgeList.add(Arrays.asList(0,1));
        edgeList.add(Arrays.asList(0,2));
        edgeList.add(Arrays.asList(1,3));
        edgeList.add(Arrays.asList(1,4));
        edgeList.add(Arrays.asList(2,5));
        edgeList.add(Arrays.asList(4,6));

        Map<Integer, List<Integer>> adjacency = new LinkedHashMap<>();
        edgeList.forEach(item ->{
            int key = item.get(0);
            int value = item.get(1);
            adjacency.putIfAbsent(key, new ArrayList<>());
            adjacency.get(key).add(value);

            adjacency.putIfAbsent(value, new ArrayList<>());
            adjacency.get(value).add(key);
        });
        System.out.println("Adjacency List");
        adjacency.forEach((key,value) -> System.out.println(key+" "+value));

        Queue<Integer> queue = new LinkedList<>();;
        int[] visited = new int[n];
        for(int i=0;i<visited.length;i++)
            visited[i]=0;

        //real impementation
        queue.add(root);
        visited[root]=1;
        List<Integer> output = new LinkedList<>();

        while(!queue.isEmpty()){
            int front = queue.peek();
            List<Integer> neighbours = adjacency.get(front);
            for(int num:neighbours){
                if(visited[num]==0){
                    queue.add(num);
                    visited[num]=1;
                }
            }
            output.add(queue.poll());
        }
        System.out.println("BFS Traversal: " + output);
    }
}
