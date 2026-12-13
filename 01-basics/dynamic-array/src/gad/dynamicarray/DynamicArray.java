package gad.dynamicarray;

import java.util.Arrays;

public class DynamicArray {
    private int[] elements;
    int maxOverhead;
    int growthFactor;

    public DynamicArray(int growthFactor, int maxOverhead) {
        if(maxOverhead <= 0 || growthFactor <= 0 || maxOverhead <= growthFactor){
            throw new IllegalArgumentException("illegale Werte für die Variablen");
        }
        elements = new int[0];
        this.maxOverhead = maxOverhead;
        this.growthFactor = growthFactor;
    }

    public int getLength() {
        return elements.length;
    }

    public Interval reportUsage(Interval usage, int minSize) {
        // array needs to get bigger
        if(minSize > elements.length || minSize * maxOverhead < elements.length) {
            if(usage.isEmpty()) {
                elements = new int[minSize * growthFactor];
                return usage;
            }
            int[] copy = elements;
            elements = new int[minSize * growthFactor];
            int j = 0;
          if(usage.getFrom() <= usage.getTo()) {
                for (int i = usage.getFrom(); i <= usage.getTo(); i++) {
                    elements[j++] = copy[i];
                }
                return new Interval.NonEmptyInterval(0, usage.getTo() - usage.getFrom());
            }else{
                int start = usage.getFrom();
                while(start != 0){
                    elements[j++] = copy[start];
                    start = (start + 1) % copy.length;
                }
                for(int i = 0; i <= usage.getTo(); i++){
                    elements[j++] = copy[i];
                }
                return new Interval.NonEmptyInterval(0, usage.getSize(copy.length) - 1);
            }
        }else{
            return usage;
        }
    }

    /*
    public Interval reportUsage(Interval usage, int minSize) {
        // Check if resizing is needed
        if (minSize > elements.length || minSize * maxOverhead < elements.length) {
            int newSize = minSize * growthFactor;
            int[] newElements = new int[newSize];

            if (!usage.isEmpty()) {
                int size = usage.getSize(elements.length);

                if (usage.getFrom() <= usage.getTo()) {
                    // Linear case - single copy
                    System.arraycopy(elements, usage.getFrom(), newElements, 0, size);
                } else {
                    // Circular case - two copies
                    int firstSegmentLength = elements.length - usage.getFrom();
                    System.arraycopy(elements, usage.getFrom(), newElements, 0, firstSegmentLength);
                    System.arraycopy(elements, 0, newElements, firstSegmentLength, usage.getTo() + 1);
                }
                return new Interval.NonEmptyInterval(0, size - 1);
            }
            elements = newElements;
            return usage;
        }
        return usage;
    }

     */

    public int get(int index) {
        if(index < 0 || index >= elements.length) throw new IllegalArgumentException("falscher Index");
        return elements[index];
    }

    public void set(int index, int value) {
        if(index < 0 || index >= elements.length) throw new IllegalArgumentException("falscher Index");
        elements[index] = value;
    }

    public void reportArray(Result result) {
        result.logArray(elements);
    }

    @Override
    public String toString() {
        return Arrays.toString(elements);
    }
}
