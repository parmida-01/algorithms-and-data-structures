package gad.graphs;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ConnectedComponents {
	private BFS search;

	public ConnectedComponents() {
		this.search = new BFS();
	}

	public ConnectedComponents(BFS search) {
		this.search = search;
	}

	public int countConnectedComponents(Graph g) {
		int n = g.getNumberOfNodes();
		int comp = 0;
		Set<Integer> visited = new HashSet<>();
		for(int i = 0; i < n ; i++){
			if(!visited.contains(i)){
				search.sssp(g, i);
				visited.addAll(search.getVisitedNodes());
				comp++;
			}
		}

		return comp;
	}
}
