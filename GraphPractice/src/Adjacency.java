import java.util.*;

public class Adjacency {
    public static void main(String[] args) {
        int n=5;
        List<List<Integer>> edgeList = new ArrayList<>();
        edgeList.add(Arrays.asList(0,1));
        edgeList.add(Arrays.asList(0,4));
        edgeList.add(Arrays.asList(1,2));
        edgeList.add(Arrays.asList(1,3));
        edgeList.add(Arrays.asList(3,4));

        Map<Integer, List<Integer>> adjacency = new LinkedHashMap<>();
        edgeList.forEach(item ->{
            int key = item.get(0);
            int value = item.get(1);
            adjacency.putIfAbsent(key, new ArrayList<>());
            adjacency.get(key).add(value);

            adjacency.putIfAbsent(value, new ArrayList<>());
            adjacency.get(value).add(key);
        });

        adjacency.forEach((key,value) -> System.out.println(key+" "+value));
    }
}
