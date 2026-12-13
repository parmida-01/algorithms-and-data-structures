package gad.simplesort;

import java.util.Arrays;
import java.util.Random;

public interface PivotFinder {

	int findPivot(int[] numbers, int from, int to);

	static PivotFinder getLastPivot() {
		return new PivotFinder() {

			@Override
			public int findPivot(int[] numbers, int from, int to) {
				return to;
			}

			@Override
			public String toString() {
				return "The last element";
			}
		};
	}

	static PivotFinder getMidPivot() {
		return new PivotFinder() {

			@Override
			public int findPivot(int[] numbers, int from, int to) {
				// TODO
				return (from + to) / 2;
			}

			@Override
			public String toString() {
				return "The middle element";
			}
		};
	}

	static PivotFinder getRandomPivot(int seed) {
		Random random = new Random(seed);

		return new PivotFinder() {
			@Override
			public int findPivot(int[] numbers, int from, int to) {
				// TODO
				return random.nextInt(from, to + 1);
			}

			@Override
			public String toString() {
				return "A random element";
			}
		};
	}

	static PivotFinder getMedianPivotFront(int numberOfConsideredElements) {
		return new PivotFinder() {
			@Override
			public int findPivot(int[] numbers, int from, int to) {
				// TODO
				int end = Math.min(from + numberOfConsideredElements - 1, to);
				int[] copy = Arrays.copyOfRange(numbers, from, end + 1);
				Arrays.sort(copy);
				int medianValue = copy[copy.length / 2];
				// Find the first occurrence of the median value in the original range
				for (int i = from; i <= end; i++) {
					if (numbers[i] == medianValue) {
						return i;
					}
				}
				return from; // fallback, though theoretically shouldn't happen
			}

			@Override
			public String toString() {
				return "The median of the first " + numberOfConsideredElements + " elements";
			}
		};
	}

	static PivotFinder getMedianPivotDistributed(int numberOfConsideredElements) {
		return new PivotFinder() {
			@Override
			public int findPivot(int[] numbers, int from, int to) {
				// TODO
				if(numberOfConsideredElements < 2){
					throw new IllegalArgumentException(" muss zumindest zwei lang sein!");
				}
				if(numberOfConsideredElements == 2){
					if(numbers[from] <= numbers[to]){
						return from;
					}
					return to;
				}
				int length = to - from;
				int step = length / (numberOfConsideredElements - 1);
				int[] copy = new int[numberOfConsideredElements];
				int j = from;
				for(int i = 0; i < numberOfConsideredElements; i++){
					copy[i] = numbers[j];
					j += step;
				}
				Arrays.sort(copy);
				int medianValue = copy[numberOfConsideredElements / 2];
				for(int i = from; i <= to; i += step){
					if(numbers[i] == medianValue){
						return i;
					}
				}

				return 0;
			}

			@Override
			public String toString() {
				return "The median of " + numberOfConsideredElements + " elements distributed throughout the array";
			}
		};
	}
}
