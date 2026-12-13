package gad.graphs;

import java.util.*;

public class BFS {


	private final Map<Integer, Node> visitedNodes = new HashMap<>();

	public BFS() {

	}


	public Set<Integer> getVisitedNodes(){
		return visitedNodes.keySet();
	}

	public void sssp(Graph g, int start) {
		visitedNodes.clear();
		Queue<Node> queue = new LinkedList<>();
		queue.add(new Node(start, 0, -1));

		while (!queue.isEmpty()) {
			Node current = queue.poll();
			if (visitedNodes.containsKey(current.id)){
				continue;
			}
			visitedNodes.put(current.id, current);

			for(Integer neighbor: g.getAllNeighbours(current.id)){
				if(!visitedNodes.containsKey(neighbor)){
					queue.add(new Node(neighbor, current.depth + 1, current.id));
				}
			}
		}
	}


	public int getDepth(int node) {
		return visitedNodes.containsKey(node) ? visitedNodes.get(node).depth : -1;
	}

	public int getParent(int node) {
		return visitedNodes.containsKey(node) ? visitedNodes.get(node).parent : -1;
	}

	private static class Node{
		int id;
		int depth;
		int parent;

		public Node(int id, int depth, int parent) {
			this.id = id;
			this.depth = depth;
			this.parent = parent;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj) return true;
			if (obj == null || getClass() != obj.getClass()) return false;
			Node other = (Node) obj;
			return this.id == other.id;
		}

		@Override
		public int hashCode() {
			return Objects.hash(id);
		}
	}
}
