import java.io.*;
import java.util.*;

class BFSV2 {

    // No. of vertices
    private int V;

    // Adjacency Lists
    private LinkedList<Integer> adj[];

    // Constructor
    @SuppressWarnings("unchecked")
    BFSV2(int v) {
        V = v;
        adj = new LinkedList[v];
        for (int i = 0; i < v; ++i)
            adj[i] = new LinkedList<Integer>();
    }

    // Function to add an edge into the BFSV2
    void addEdge(int v, int w) {
        adj[v].add(w);
    }

    // prints BFSV2 traversal from a given source s
    void BFSV2(int s) {
        // Mark all the vertices as not visited(By default
        // set as false)
        boolean visited[] = new boolean[V];

        // Create a queue for BFSV2
        LinkedList<Integer> queue = new LinkedList<Integer>();

        // Mark the current node as visited and enqueue it
        visited[s] = true;
        queue.add(s);

        while (queue.size() != 0) {

            // Dequeue a vertex from queue and print it
            s = queue.poll();
            System.out.print(s + " ");

            // Get all adjacent vertices of the dequeued
            // vertex s.
            // If an adjacent has not been visited,
            // then mark it visited and enqueue it
            Iterator<Integer> i = adj[s].listIterator();
            while (i.hasNext()) {
                int n = i.next();
                if (!visited[n]) {
                    visited[n] = true;
                    queue.add(n);
                }
            }
        }
    }

    // Driver code
    public static void main(String args[]) {

        int V = Integer.parseInt(args[0]);
        BFSV2 g = new BFSV2(V);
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
                    totalEdges++;
                }
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading the input file.");
            return;
        }

        long startTime = System.nanoTime(); // Record the start time

        System.out.println("Following is Breadth First Traversal (starting from vertex 2)");
        //g.BFSV2(2);

        long endTime = System.nanoTime(); // Record the end time
        double timeSpentMilliseconds = (endTime - startTime) / 1e6; // Calculate time spent in milliseconds

        System.out.println("The total number of vertices is: " + V);
        System.out.println("The total number of edges is: " + totalEdges);
        System.out.println("Time spent to process data (in milliseconds): " + timeSpentMilliseconds);
    }
}

// This code is contributed by Aakash Hasija
