package gad.sortingHeaps;

import java.util.Arrays;

public class NaryHeap {

	private int dotSize;
	private int dimension;
	private Result result;
	private int[] values;

	public NaryHeap(int[] values, int dimension, Result result) {
		this.values = values;
		dotSize = values.length;
		this.dimension = dimension;
		this.result = result;
		build(this.values);
	}

	public NaryHeap(int[] values, int dimension, int maxSize, Result result) {
		if (maxSize > values.length) {
			this.values = new int[maxSize];
			for (int i = 0; i < values.length; i++) {
				this.values[i] = values[i];
			}
		} else {
			this.values = values;
		}
		dotSize = values.length;
		this.dimension = dimension;
		this.result = result;
		build(this.values);
	}

	public int[] getHeap() {
		return values;
	}

	public int getParentIndex(int index) {
		if(index % dimension == 0){
			return index / dimension - 1;
		}
		return index / dimension;
	}

	public int getChildIndex(int childIndex, int nodeIndex) {
		return nodeIndex * dimension + childIndex + 1;
	}


	public void insert(int value) {
		if(values.length < dotSize + 1){
			values = Arrays.copyOf(values, values.length + 1);
		}
		values[dotSize] = value;
		siftUp(values, dotSize++);
	}

	public int extractMax() {
		int max = values[0];
		swap(0, --dotSize);
		siftDown(values, 0);
		return max;
	}

	public void merge(NaryHeap other) {
		int[] otherValues = other.getHeap();
		for(int i = 0; i < other.dotSize; i++){
			insert(otherValues[i]);
		}
	}

	public static void heapSort(int[] array, int dimension, Result result) {
		NaryHeap naryHeap = new NaryHeap(array, dimension, result);
		while(naryHeap.dotSize > 0){
			naryHeap.extractMax();
		}
	}

	public String dot() {
		StringBuilder sb = new StringBuilder();
		sb.append("graph {").append(System.lineSeparator());
		if (dotSize > 0) {
			sb.append(String.format("\t%d [label=\"%d\"];%n", 0, getHeap()[0]));
		}
		for (int i = 1; i < dotSize; i++) {
			sb.append(String.format("\t%d -- %d;%n", getParentIndex(i), i));
			sb.append(String.format("\t%d [label=\"%d\"];%n", i, getHeap()[i]));
		}
		sb.append(System.lineSeparator()).append("}");
		return sb.toString();
	}

	// die kleinen sinken runter
	private void siftDown(int[] values, int index) {
		// if it's a leaf
		if(isLeaf(index)) return;
		// index und den Wert speichern
		int indexToChange = 0;
		int valueToChange = values[getChildIndex(indexToChange, index)];
		//maximales Kind finden
		for(int i = 1; i < dimension; i++){
			int childIndex = getChildIndex(i, index);
			if( childIndex == dotSize) break;
			if(values[childIndex] > valueToChange){
				valueToChange = values[childIndex];
				indexToChange = i;
			}
		}
		//totalIndex
		int totalIndex = index * dimension + indexToChange +1;
		// probieren ob das jetzige value größer ist.
		if(valueToChange > values[index]){
			swap(index, totalIndex);
		}
		siftDown(values, totalIndex);
	}

	// die maxima hochbringen
	private void siftUp(int[] values, int index){
		while(index > 0 && values[index] > values[getParentIndex(index)]){
			int parentIndex = getParentIndex(index);
			swap(parentIndex, index);
			index = parentIndex;
		}
	}

	private void swap(int i, int j){
		int tmp = values[i];
		values[i] = values[j];
		values[j] = tmp;
		result.logSwap(i, j);
	}

	private boolean isLeaf(int index){
		if(index * dimension + 1 < dotSize){
			return false;
		}
		return true;
	}

	private void build(int[] values){
		for(int i = values.length; i > -1; i--){
			if(isLeaf(i)) continue;
			siftDown(values, i);
		}
	}

	public static void main(String[] args){
		NaryHeap naryHeap = new NaryHeap(new int[]{4,1,6,7,2,3,5}, 2, new StudentResult());
		naryHeap.insert(20);
		System.out.println(naryHeap.dot());
		System.out.println(naryHeap.extractMax());
		System.out.println(naryHeap.dot());
		heapSort(new int[]{89,1,244,53,52,3,5}, 3, new StudentResult());

	}
}
