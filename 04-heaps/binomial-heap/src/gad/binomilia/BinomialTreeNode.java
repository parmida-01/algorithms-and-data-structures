package gad.binomilia;

import java.lang.reflect.Array;
import java.util.Arrays;

public class BinomialTreeNode {
	private int element;
	private BinomialTreeNode[] children;

	public BinomialTreeNode(int element) {
		this.element = element;
		children = new BinomialTreeNode[0];
	}

	public int min() {
		return element;
	}

	public int rank() {
		return children.length;
	}

	public BinomialTreeNode getChildWithRank(int rank) {
		if(rank >= rank()) return null;
		return children[rank];
	}

	public static BinomialTreeNode merge(BinomialTreeNode a, BinomialTreeNode b) {
		if(b.min() < a.min()){
			BinomialTreeNode tmp = a;
			a = b;
			b = tmp;
		}

		// Handle null children arrays
		if (a.children == null) {
			a.children = new BinomialTreeNode[1];
			a.children[0] = b;
		} else {
			// Create new array with space for one more child
			BinomialTreeNode[] newChildren = new BinomialTreeNode[a.children.length + 1];

			// Copy existing children
			System.arraycopy(a.children, 0, newChildren, 0, a.children.length);

			// Add the new child at the end (maintaining binomial heap property)
			newChildren[a.children.length] = b;

			a.children = newChildren;
		}

		return a;
	}

	public BinomialTreeNode[] getChildren() {
		return children;
	}


	public int dotNode(StringBuilder sb, int idx) {
		sb.append(String.format("\t\t%d [label=\"%d\"];%n", idx, element));
		int rank = rank();
		int next = idx + 1;
		for (int i = 0; i < rank; i++) {
			next = getChildWithRank(i).dotLink(sb, idx, next);
		}
		return next;
	}

	private int dotLink(StringBuilder sb, int idx, int next) {
		sb.append(String.format("\t\t%d -> %d;%n", idx, next));
		return dotNode(sb, next);
	}
}
