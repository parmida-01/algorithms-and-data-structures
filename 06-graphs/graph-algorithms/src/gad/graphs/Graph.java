package gad.graphs;

import java.util.*;

public class Graph {

	int id = 0;
	HashMap<Integer, List<Edge>> adjacencyList = new HashMap<>();

	private static class Edge{
		int target;
		int weight;

		public Edge(int target, int weight) {
			this.target = target;
			this.weight = weight;
		}
	}
	public int addNode() {adjacencyList.put(id, new ArrayList<>());
		return id++;
	}

	public void addEdge(int indexA, int indexB, int weight) {
		if(!adjacencyList.containsKey(indexA) || !adjacencyList.containsKey(indexB)){
			throw new IllegalArgumentException("Node not found!");
		}
		adjacencyList.get(indexA).add(new Edge(indexB, weight));
	}

	public void addBidirectionalEdge(int indexA, int indexB, int weight) {
		addEdge(indexA, indexB, weight);
		addEdge(indexB, indexA, weight);
	}

	public int getShortestWeightBetweenNeighbours(int indexA, int indexB) {
		if(!adjacencyList.containsKey(indexA) || !adjacencyList.containsKey(indexB)){
			throw new IllegalArgumentException("Node not found!");
		}
		return adjacencyList.get(indexA).stream()
				.filter(edge -> edge.target == indexB)
				.mapToInt(edge -> edge.weight)
				.min()
				.orElseThrow(()-> new NoSuchElementException("there is no edge between A and B"));
	}

	public Collection<Integer> getAllNeighbours(int index) {
		if(!adjacencyList.containsKey(index)){
			throw new IllegalArgumentException("Node not found");
		}
		return adjacencyList.get(index)
				.stream()
				.map(edge -> edge.target)
				.distinct()
				.toList();
	}

	public int getNumberOfNodes() {
		return adjacencyList.size();
	}

	public static void main(String[] args){

	}
}
