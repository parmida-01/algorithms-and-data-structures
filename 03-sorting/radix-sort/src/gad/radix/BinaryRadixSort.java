package gad.radix;

import java.util.Arrays;
import java.util.Random;

public final class BinaryRadixSort {

    private BinaryRadixSort() {
    }

    public static int key(int element, int binPlace) {
        return (element >> binPlace) & 1;
    }

    public static void kSort(BinaryBucket from, BinaryBucket to, int binPlace) {
        int[] bucketFrom = from.toArray();
        for(int i = 0; i < bucketFrom.length; i++){
            int element = bucketFrom[i];
            if(key(element, binPlace) == 0){
                to.insertLeft(element);
            }else{
                to.insertRight(element);
            }
        }
    }

    public static void lastSort(BinaryBucket from, int[] to) {
        int[] last = from.getBucket();
        int index = 0;
        for(int i = last.length - 1; i >= from.getMid(); i--){
            to[index++] = last[i];
        }
       for(int i = 0; i < from.getMid(); i++){
           to[index++] = last[i];
       }
    }

    public static void sort(int[] elements, Result result) {
        BinaryBucket from = new BinaryBucket(elements.length);
        for(int i = 0; i < elements.length; i++){
            from.insertLeft(elements[i]);
        }
        BinaryBucket to = new BinaryBucket(elements.length);
        for(int i = 0; i < 32; i++){
            kSort(from, to, i);
            result.logArray(to.getBucket());
            from = to;
            to = new BinaryBucket(elements.length);
        }
        lastSort(from, elements);
    }

    public static void main(String[] args) {
//        int[] test = new int[10_000_000];
//        Random random = new Random();
//        for (int i = 0; i < test.length; i++) {
//            test[i] = random.nextInt(Integer.MAX_VALUE);
//        }
//        int[] testTwo = Arrays.copyOf(test, test.length);
//
//        long start = System.nanoTime();
//        sort(test, ignored -> {
//        });
//        long binaryTime = System.nanoTime() - start;
//
//        start = System.nanoTime();
//        RadixSort.sort(testTwo, ignored -> {
//        });
//        long decimalTime = System.nanoTime() - start;
//
//        System.out.println("Korrekt sortiert:" + Arrays.equals(test, testTwo));
//        System.out.println("Binary: " + binaryTime / 1_000_000);
//        System.out.println("Decimal: " + decimalTime / 1_000_000);

        int[] test = {1, 2, -3, 456, 28};
        sort(test, new StudentResult());
        System.out.println(test.toString());
    }
}
