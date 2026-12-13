package gad.graphs;

import java.util.*;

public class Dijkstra {

	private List<Integer> path = new ArrayList<>();
	private int pathLength = 0;

	public void findRoute(Graph g, int startIndex, int goalIndex, Result result) {
		int n = g.getNumberOfNodes();
		int[] dist = new int[n];
		int[] prev = new int[n];

		boolean[] visited = new boolean[n];

		Arrays.fill(dist, Integer.MAX_VALUE);
		Arrays.fill(prev, -1);

		PriorityQueue<DijkstraNode> pq = new PriorityQueue<>();
		dist[startIndex] = 0;
		pq.add(new DijkstraNode(startIndex, 0));

		while(!pq.isEmpty()){
			DijkstraNode current = pq.poll();
			int u = current.id;

			if(visited[u]){
				continue;
			}
			visited[u] = true;

			result.addNode(u, dist[u]);

			Collection<Integer> neighbours = g.getAllNeighbours(u);
			result.addNeighbours(neighbours);

			for(int v: neighbours){
				try{
					int weight = g.getShortestWeightBetweenNeighbours(u, v);
					if(dist[u] + weight < dist[v]){
						dist[v] = dist[u] + weight;
						prev[v] = u;
						pq.add(new DijkstraNode(v, dist[v]));
					}
				}catch(NoSuchElementException e){

				}
			}
		}

		if(dist[goalIndex] == Integer.MAX_VALUE){
			path = new ArrayList<>();
			pathLength = 0;
			throw new NoSuchElementException("Kein Pfad von " + startIndex + "zu "+ goalIndex);
		}

		if(!visited[goalIndex]){
			result.addNode(goalIndex, dist[goalIndex]);
		}

		LinkedList<Integer> reconstructed = new LinkedList<>();
		for(int at = goalIndex; at != -1; at = prev[at]){
			reconstructed.addFirst(at);
		}
		this.path = reconstructed;
		pathLength = dist[goalIndex];
	}

	public List<Integer> getShortestPath() {
		return Collections.unmodifiableList(path);
	}

	public int getShortestPathLength() {
		return pathLength;
	}

	private static class DijkstraNode implements Comparable<DijkstraNode>{
		int id;
		int distance;

		public DijkstraNode(int id, int distance) {
			this.id = id;
			this.distance = distance;
		}

		@Override
		public int compareTo(DijkstraNode other){
			return Integer.compare(this.distance, other.distance);
		}
	}

}
