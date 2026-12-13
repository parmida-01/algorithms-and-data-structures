package gad.simplesort;

public class DualPivotQuicksort extends SortAlgorithm {
	private DualPivotFinder pivotFinder;
	private int selectionSortSize;
	private Selectionsort selectionSort;

	public DualPivotQuicksort(DualPivotFinder pivotFinder, int selectionSortSize) {
		this.pivotFinder = pivotFinder;
		this.selectionSortSize = selectionSortSize;
		// TODO: Selectionsort Optimierung
		selectionSort = new Selectionsort();
	}

	@Override
	public void sort(int[] numbers, Result result, int from, int to) {
		// TODO
		// leerer oder ungültiger Bereich
		if(from >= to) return;

		//Anfang loggen
		result.startQuicksort(numbers, from, to);

		//optimierung der kleinen Bereiche
		int length = to - from + 1;
		if(length <= selectionSortSize){
			selectionSort.sort(numbers, result, from, to);
		}else{
			int[] pivot = pivotFinder.findPivot(numbers, from, to);

			swap(numbers, to, pivot[1]);
			swap(numbers, from, pivot[0]);


			//Arrayteil loggen
			result.logPartialArray(numbers,from,to);
		}
	}

	@Override
	public String toString() {
		return "DualPivotQuicksort (Pivot: " + pivotFinder + ", Selectionsort for: " + selectionSortSize + ")";
	}
}
