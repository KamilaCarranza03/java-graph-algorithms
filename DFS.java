import java.io.*;
import java.util.*;

class DFS {
    private int V;
    private LinkedList<Integer> adj[];

    @SuppressWarnings("unchecked")
    DFS(int v) {
        V = v;
        adj = new LinkedList[v];
        for (int i = 0; i < v; ++i)
            adj[i] = new LinkedList<>();
    }

    void addEdge(int v, int w) {
        adj[v].add(w);
    }

    void DFSUtil(int v, boolean visited[]) {
        visited[v] = true;
        System.out.print(v + " ");
        Iterator<Integer> i = adj[v].listIterator();
        while (i.hasNext()) {
            int n = i.next();
            if (!visited[n])
                DFSUtil(n, visited);
        }
    }

    void DFS(int v) {
        boolean visited[] = new boolean[V];
        DFSUtil(v, visited);
    }

    public static void main(String args[]) {

        int V = Integer.parseInt(args[0]);
        DFS g = new DFS(V);

        try {
            String filename = args[1];
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] values = line.split(" ");
                if (values.length == 2) {
                    int source = Integer.parseInt(values[0]);
                    int destination = Integer.parseInt(values[1]);
                    g.addEdge(source, destination);
                }
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading the input file.");
            return;
        }

        System.out.println("Following is Depth First Traversal (starting from vertex 2)");
        g.DFS(2);
    }
}
