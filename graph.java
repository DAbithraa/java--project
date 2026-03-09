import java.util.*;

public class GraphTraversal {

    static void bfs(ArrayList<ArrayList<Integer>> adj, int start, boolean visited[]) {
        Queue<Integer> q = new LinkedList<>();
        
        visited[start] = true;
        q.add(start);

        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");

            for (int i : adj.get(node)) {
                if (!visited[i]) {
                    visited[i] = true;
                    q.add(i);
                }
            }
        }
    }

    static void dfs(ArrayList<ArrayList<Integer>> adj, int node, boolean visited[]) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int i : adj.get(node)) {
            if (!visited[i]) {
                dfs(adj, i, visited);
            }
        }
    }

    public static void main(String[] args) {

        int v = 5;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(1).add(3);
        adj.get(1).add(4);

        boolean visited[] = new boolean[v];

        System.out.print("BFS: ");
        bfs(adj, 0, visited);

        Arrays.fill(visited, false);

        System.out.print("\nDFS: ");
        dfs(adj, 0, visited);
    }
}