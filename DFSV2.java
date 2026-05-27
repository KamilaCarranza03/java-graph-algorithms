import java.io.*;
import java.util.*;

class DFSV2 {
    private int V;
    private LinkedList<Integer> adj[];

    @SuppressWarnings("unchecked")
    DFSV2(int v) {
        V = v;
        adj = new LinkedList[v];
        for (int i = 0; i < v; ++i)
            adj[i] = new LinkedList<>();
    }

    void addEdge(int v, int w) {
        adj[v].add(w);
    }

    void DFSV2Util(int v, boolean visited[]) {
        visited[v] = true;
        System.out.print(v + " ");
        Iterator<Integer> i = adj[v].listIterator();
        while (i.hasNext()) {
            int n = i.next();
            if (!visited[n])
                DFSV2Util(n, visited);
        }
    }

    void DFSV2(int v) {
        boolean visited[] = new boolean[V];
        DFSV2Util(v, visited);
    }

    public static void main(String args[]) {

        int V = Integer.parseInt(args[0]);
        DFSV2 g = new DFSV2(V);
        int totalEdges = 0; // Initialize the total edges counter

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
                    totalEdges++; // Increment the total edges count
                }
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading the input file.");
            return;
        }

        long startTime = System.nanoTime(); // Record the start time

        System.out.println("Following is Depth First Traversal (starting from vertex 2)");
        //g.DFSV2(2);

        long endTime = System.nanoTime(); // Record the end time
        double timeSpentMilliseconds = (endTime - startTime) / 1e6; // Calculate time spent in milliseconds

        System.out.println("The total number of vertices is: " + V);
        System.out.println("The total number of edges is: " + totalEdges);
        System.out.println("Time spent to process data (in milliseconds): " + timeSpentMilliseconds);

    }
}
