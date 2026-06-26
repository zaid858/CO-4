import java.util.*;

class Edge {
    int source, destination, weight;

    Edge(int source, int destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }
}

public class UberDispatchBellmanFord {

    static final int INF = Integer.MAX_VALUE;

    public static void bellmanFord(List<Edge> edges, int vertices, int source) {

        int[] distance = new int[vertices];

        Arrays.fill(distance, INF);
        distance[source] = 0;

        System.out.println("=== Uber Driver Dispatch Network (Bellman-Ford) ===\n");

        for (int i = 1; i <= vertices - 1; i++) {

            boolean updated = false;

            for (Edge edge : edges) {

                if (distance[edge.source] != INF &&
                        distance[edge.source] + edge.weight < distance[edge.destination]) {

                    distance[edge.destination] =
                            distance[edge.source] + edge.weight;

                    updated = true;
                }
            }

            System.out.println("Iteration " + i);
            System.out.println("Distances:");

            System.out.println("HQ (0) = " + distance[0]);
            System.out.println("X1 (1) = " + distance[1]);
            System.out.println("X2 (2) = " + distance[2]);
            System.out.println("X3 (3) = " + distance[3]);
            System.out.println("EC (4) = " + distance[4]);

            System.out.println("----------------------------------");

            if (!updated)
                break;
        }

        boolean negativeCycle = false;

        for (Edge edge : edges) {

            if (distance[edge.source] != INF &&
                    distance[edge.source] + edge.weight <
                            distance[edge.destination]) {

                negativeCycle = true;
                break;
            }
        }

        if (negativeCycle) {
            System.out.println("\nNegative Cycle Detected!");
        } else {
            System.out.println("\nNo Negative Cycle Found");
        }

        System.out.println("\nShortest minimum cost from HQ to all zones:");

        System.out.println("HQ (0) = " + distance[0]);
        System.out.println("X1 (1) = " + distance[1]);
        System.out.println("X2 (2) = " + distance[2]);
        System.out.println("X3 (3) = " + distance[3]);
        System.out.println("EC (4) = " + distance[4]);

        System.out.println("\nMinimum dispatch cost from HQ to EC = "
                + distance[4]);

        System.out.println("\nTime Complexity = O(V * E)");

        System.out.println("\nProgram completed successfully.");
    }

    public static void main(String[] args) {

        int vertices = 5;

        List<Edge> edges = new ArrayList<>();

        // HQ=0, X1=1, X2=2, X3=3, EC=4

        edges.add(new Edge(0, 1, 6));
        edges.add(new Edge(0, 2, 7));

        edges.add(new Edge(1, 2, 8));
        edges.add(new Edge(1, 3, 5));
        edges.add(new Edge(1, 4, -4));

        edges.add(new Edge(2, 3, -3));
        edges.add(new Edge(2, 4, 9));

        edges.add(new Edge(3, 1, -2));

        edges.add(new Edge(4, 0, 2));
        edges.add(new Edge(4, 3, 7));

        bellmanFord(edges, vertices, 0);
    }
}