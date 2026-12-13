package gad.binarysearch;

import gad.binarysearch.Interval.NonEmptyInterval;

public final class BinSea {

    private BinSea() {
    }

    public static int search(int[] sortedData, int value, Result result) {
        int l = 0;
        int r = sortedData.length - 1;
        while(l < r){
            int m = (l + r) / 2;
            result.addStep(m);
            if(sortedData[m] == value){
                return m;
            } else if(sortedData[m] < value){
                l = m +1;
            }else{
                r = m -1;
            }
        }
        return l;
    }

    public static int search(int[] sortedData, int value, boolean lowerBound, Result result) {

        int index = search(sortedData, value, result);

        if(sortedData[0] > value && !lowerBound) return -1;
        if(sortedData[sortedData.length - 1] < value && lowerBound) return -1;

        if(lowerBound){
            if(sortedData[index] >= value){
                while(index > 0 && sortedData[index -1] >= value){
                    index--;
                }
            }else{
                while (index + 1 < sortedData.length && sortedData[index] < value){
                    index++;
                }
            }
        }else{
            if(sortedData[index] <= value){
                while(index + 1 < sortedData.length && sortedData[index + 1] <= value){
                    index++;
                }
            }else {
                while (index > 0 && sortedData[index] > value) {
                    index--;
                }
            }
        }

        return index;
    }

    public static Interval search(int[] sortedData, NonEmptyInterval valueRange, Result resultLower, Result resultHigher) {
        int indexLow = search(sortedData, valueRange.getFrom(), true, resultLower);
        if(indexLow == -1) return Interval.EmptyInterval.getEmptyInterval();
        int indexHigh = search(sortedData, valueRange.getTo(), false, resultHigher);
        if(indexHigh == -1) return Interval.EmptyInterval.getEmptyInterval();
        return Interval.fromArrayIndices(indexLow, indexHigh);
    }

    public static void main(String[] args) {
        int[] array = new int[] { 2, 7, 7, 42, 69, 1337, 2000, 9001 };

        System.out.println(search(array, 7, new StudentResult()));
        System.out.println(search(array, 100, new StudentResult()));

        System.out.println(search(array, 7, true, new StudentResult()));
        System.out.println(search(array, 100, true, new StudentResult()));
        System.out.println(search(array, 1, false, new StudentResult()));

        System.out.println(search(array, new NonEmptyInterval(7, 1500), new StudentResult(), new StudentResult()));
        System.out.println(search(array, new NonEmptyInterval(9002, 10000), new StudentResult(), new StudentResult()));
    }
}
