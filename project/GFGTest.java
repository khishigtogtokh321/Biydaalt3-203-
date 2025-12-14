package project;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class GFGTest {

    private List<List<Node>> buildSampleGraph(int V) {
        List<List<Node>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());

        adj.get(0).add(new Node(1, 9));
        adj.get(0).add(new Node(2, 6));
        adj.get(0).add(new Node(3, 5));
        adj.get(0).add(new Node(4, 3));

        adj.get(2).add(new Node(1, 2));
        adj.get(2).add(new Node(3, 4));

        return adj;
    }

    @Test
    void dijkstra_shouldReturnCorrectDistances_forSampleGraph() {
        int V = 5;
        int source = 0;
        List<List<Node>> adj = buildSampleGraph(V);

        GFG g = new GFG(V);
        g.dijkstra(adj, source);

        int[] dist = g.getDist();

       
        assertArrayEquals(new int[]{0, 8, 6, 5, 3}, dist);
    }

    @Test
    void dijkstra_shouldKeepINF_forUnreachableNode() {
        int V = 3;
        int source = 0;

        List<List<Node>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
        adj.get(0).add(new Node(1, 2));

        GFG g = new GFG(V);
        g.dijkstra(adj, source);

        int[] dist = g.getDist();

        assertEquals(0, dist[0]);
        assertEquals(2, dist[1]);
        assertEquals(Integer.MAX_VALUE, dist[2]); // unreachable
    }
}
