package gad.simplesort;

import java.util.Arrays;
import java.util.Random;

public interface DualPivotFinder {

	int[] findPivot(int[] numbers, int from, int to);

	static DualPivotFinder getFirstLastPivot() {
		return new DualPivotFinder() {

			@Override
			public int[] findPivot(int[] numbers, int from, int to) {
				// TODO
				return new int[]{from, to};
			}

			@Override
			public String toString() {
				return "The first and last element";
			}
		};
	}

	static DualPivotFinder getRandomPivot(int seed) {
		Random random = new Random(seed);

		return new DualPivotFinder() {
			@Override
			public int[] findPivot(int[] numbers, int from, int to) {
				// TODO
				int firstPivot = random.nextInt(from, to + 1);
				int secondPivot;
				do {
					secondPivot = random.nextInt(from, to + 1);
				} while (secondPivot == firstPivot);

				return new int[]{firstPivot, secondPivot};
			}

			@Override
			public String toString() {
				return "Two random elements";
			}
		};
	}

	static DualPivotFinder getMedianPivotFront(int numberOfConsideredElements) {
		return new DualPivotFinder() {
			@Override
			public int[] findPivot(int[] numbers, int from, int to) {
				// TODO
				int end = Math.min(from + numberOfConsideredElements - 1, to);
				int[] copy = Arrays.copyOfRange(numbers, from, end + 1);
				Arrays.sort(copy);
				int medianValue1 = copy[copy.length / 3];
				int medianValue2 = copy[copy.length * 2 / 3];
				int[] result = new int[2];
				int found = 0;
				for(int i = from; i <= end && found < 2; i++){
					if(numbers[i] == medianValue1){
						result[0] = i;
						found++;
					}
					if(numbers[i] == medianValue2){
						result[1] = i;
						found++;
					}
				}
				return result;
			}

			@Override
			public String toString() {
				return "The thirds of the first " + numberOfConsideredElements + " elements";
			}
		};
	}

	static DualPivotFinder getMedianPivotDistributed(int numberOfConsideredElements) {
		return new DualPivotFinder() {
			@Override
			public int[] findPivot(int[] numbers, int from, int to) {
				// TODO
				// ungültige Argumente
				if(numberOfConsideredElements < 2 || to - from + 1 < 2){
					throw new IllegalArgumentException();
				}
				//Antwort
				int[] result = new int[2];
				// Die Länge ohne das erste Element
				int length = to - from;
				// Schrittgröße
				int step = length / (numberOfConsideredElements - 1);
				// Speicherplatz für die ELemente
				int[] copy = new int[numberOfConsideredElements];
				// Elemente in den Speicherplatz kopieren
				int j = from;
				for(int i = 0; i < numberOfConsideredElements; i++){
					copy[i] = numbers[j];
					j += step;
				}
				// Speicherarray sortieren
				Arrays.sort(copy);
				// die mittige Werte finden
				int medianValue1 = copy[numberOfConsideredElements / 3];
				int medianValue2 = copy[numberOfConsideredElements * 2 / 3];
				// flag um die Suche zu beenden
				int found = 0;
				// die Indizies im Original Array herausfinden
				for(int i = from; i <= to && found < 2; i += step){
					if(numbers[i] == medianValue1){
						result[0] = i;
						found++;
					}
					if(numbers[i] == medianValue2){
						result[1] = i;
						found++;
					}
				}
				return result;
			}

			@Override
			public String toString() {
				return "The thirds of " + numberOfConsideredElements + " elements distributed thoughout the array";
			}
		};
	}
}
