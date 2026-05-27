import java.io.*;
import java.util.*;

public class KruskalMST {
    static class Edge {
        int src, dest, weight;

        public Edge(int src, int dest, int weight) {
            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }
    }

    static class Subset {
        int parent, rank;

        public Subset(int parent, int rank) {
            this.parent = parent;
            this.rank = rank;
        }
    }

    public static void main(String[] args) {

        int V = 0;
        List<Edge> graphEdges = new ArrayList<Edge>();

        try {
            String filename = args[0];
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] values = line.split(" ");
                if (values.length == 3) {
                    int source = Integer.parseInt(values[0]);
                    int destination = Integer.parseInt(values[1]);
                    int weight = Integer.parseInt(values[2]);
                    graphEdges.add(new Edge(source, destination, weight));
                    V = Math.max(V, Math.max(source, destination) + 1);
                }
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading the input file.");
            return;
        }

        kruskals(V, graphEdges, args[1]);
    }

    private static void kruskals(int V, List<Edge> edges, String outputFileName) {
        int j = 0;
        int noOfEdges = 0;

        Subset subsets[] = new Subset[V];
        Edge results[] = new Edge[V];

        for (int i = 0; i < V; i++) {
            subsets[i] = new Subset(i, 0);
        }

        edges.sort(Comparator.comparingInt(edge -> edge.weight));

        while (noOfEdges < V - 1) {
            Edge nextEdge = edges.get(j);
            int x = findRoot(subsets, nextEdge.src);
            int y = findRoot(subsets, nextEdge.dest);

            if (x != y) {
                results[noOfEdges] = nextEdge;
                union(subsets, x, y);
                noOfEdges++;
            }

            j++;
        }

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFileName));
            int minCost = 0;
            for (int i = 0; i < noOfEdges; i++) {
                writer.write(results[i].src + " -- " + results[i].dest + " == " + results[i].weight + "\n");
                minCost += results[i].weight;
            }
            writer.write("Total cost of MST: " + minCost);
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing to the output file.");
        }
    }

    private static void union(Subset[] subsets, int x, int y) {
        int rootX = findRoot(subsets, x);
        int rootY = findRoot(subsets, y);

        if (subsets[rootY].rank < subsets[rootX].rank) {
            subsets[rootY].parent = rootX;
        } else if (subsets[rootX].rank < subsets[rootY].rank) {
            subsets[rootX].parent = rootY;
        } else {
            subsets[rootY].parent = rootX;
            subsets[rootX].rank++;
        }
    }

    private static int findRoot(Subset[] subsets, int i) {
        if (subsets[i].parent == i)
            return subsets[i].parent;

        subsets[i].parent = findRoot(subsets, subsets[i].parent);
        return subsets[i].parent;
    }
}
