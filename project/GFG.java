package project;

// Java Program to Implement Dijkstra's Algorithm Using Priority Queue
import java.util.*;

public class GFG {

	private int dist[];
	private Set<Integer> settled;
	private PriorityQueue<Node> pq;
	private int V;
	List<List<Node>> adj;

	public GFG(int V) {
		this.V = V;
		dist = new int[V];
		settled = new HashSet<>();
		pq = new PriorityQueue<>(V, new Node()); // Node comparator ашиглаж байна
	}
	public int[] getDist() {
	    return dist;
	}

	public void dijkstra(List<List<Node>> adj, int src) {
		this.adj = adj;

		for (int i = 0; i < V; i++) {
			dist[i] = Integer.MAX_VALUE;
		}

		pq.add(new Node(src, 0));
		dist[src] = 0;

		while (settled.size() != V) {

			if (pq.isEmpty()) {
				return;
			}
			int u = pq.remove().node;

			if (settled.contains(u)) {
				continue;
			}
			settled.add(u);
			e_Neighbours(u);
		}
	}

	private void e_Neighbours(int u) {
		int edgeDistance;
		int newDistance;

		for (int i = 0; i < adj.get(u).size(); i++) {
			Node v = adj.get(u).get(i);

			if (!settled.contains(v.node)) {
				edgeDistance = v.cost;
				newDistance = dist[u] + edgeDistance;

				if (newDistance < dist[v.node])
					dist[v.node] = newDistance;

				pq.add(new Node(v.node, dist[v.node]));
			}
		}
	}

	public static void main(String[] arg) {
		int V = 5;
		int source = 0;

		List<List<Node>> adj = new ArrayList<>();

		for (int i = 0; i < V; i++) {
			adj.add(new ArrayList<>());
		}

		adj.get(0).add(new Node(1, 9));
		adj.get(0).add(new Node(2, 6));
		adj.get(0).add(new Node(3, 5));
		adj.get(0).add(new Node(4, 3));

		adj.get(2).add(new Node(1, 2));
		adj.get(2).add(new Node(3, 4));

		GFG dpq = new GFG(V);
		dpq.dijkstra(adj, source);

		System.out.println("The shorted path from node :");

		for (int i = 0; i < dpq.dist.length; i++)
			System.out.println(source + " to " + i + " is " + dpq.dist[i]);
	}
}
