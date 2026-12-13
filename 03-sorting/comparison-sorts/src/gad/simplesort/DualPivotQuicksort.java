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
		// leerer oder ungültiger Bereich
		if(from >= to) return;

		//Anfang loggen
		result.startDualPivotQuicksort(numbers, from, to);

		//optimierung der kleinen Bereiche
		int length = to - from + 1;
		if(length <= selectionSortSize){
			selectionSort.sort(numbers, result, from, to);
		}else{
			int[] pivot = pivotFinder.findPivot(numbers, from, to);

			// Pivots an den Rand bringen: kleinerer links, größerer rechts
			swap(numbers, from, pivot[0]);
			// lag der zweite Pivot ganz links, wurde er gerade verschoben
			swap(numbers, to, pivot[1] == from ? pivot[0] : pivot[1]);
			if(numbers[from] > numbers[to]){
				swap(numbers, from, to);
			}
			int p1 = numbers[from];
			int p2 = numbers[to];

			// [from+1, less-1] < p1, [less, i-1] dazwischen, [greater+1, to-1] > p2
			int less = from + 1;
			int greater = to - 1;
			int i = less;
			while(i <= greater){
				if(numbers[i] < p1){
					swap(numbers, i++, less++);
				}else if(numbers[i] > p2){
					swap(numbers, i, greater--);
				}else{
					i++;
				}
			}

			// Pivots an die richtige Stelle verschieben
			swap(numbers, from, --less);
			swap(numbers, to, ++greater);

			//Arrayteile loggen
			result.logPartialArray(numbers, from, less - 1);
			result.logPartialArray(numbers, less + 1, greater - 1);
			result.logPartialArray(numbers, greater + 1, to);

			sort(numbers, result, from, less - 1);
			// bei gleichen Pivots sind alle Elemente dazwischen gleich
			if(p1 < p2){
				sort(numbers, result, less + 1, greater - 1);
			}
			sort(numbers, result, greater + 1, to);
		}
	}

	@Override
	public String toString() {
		return "DualPivotQuicksort (Pivot: " + pivotFinder + ", Selectionsort for: " + selectionSortSize + ")";
	}
}
