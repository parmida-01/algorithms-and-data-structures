package gad.dynamicarray;

public class RingQueue implements Queue {
    private DynamicArray array;
    private Result result;
    private Interval interval = Interval.EmptyInterval.getEmptyInterval();

    public RingQueue(int growthFactor, int maxOverhead, Result result) {
        array = new DynamicArray(growthFactor,maxOverhead);
        this.result = result;
    }

    @Override
    public int size() {
        if(interval.isEmpty()) return 0;
        return interval.getSize(array.getLength());
    }

    @Override
    public void pushBack(int value) {
        interval = array.reportUsage(interval, size() + 1);
        if(interval.isEmpty()){
            array.set(0, value);
            interval = new Interval.NonEmptyInterval(0, 0);
        }else {
            int index = (interval.getTo() + 1) % array.getLength();
            array.set(index, value);
            interval = new Interval.NonEmptyInterval(interval.getFrom(), index);
        }
        array.reportArray(result);
    }

    @Override
    public int popFront() {
        if(interval.isEmpty()) throw new IndexOutOfBoundsException("Error: no value left");
        int value = array.get(interval.getFrom());
        interval = array.reportUsage((size() == 1) ? Interval.EmptyInterval.getEmptyInterval() : new Interval.NonEmptyInterval((interval.getFrom() + 1) % array.getLength(), interval.getTo()), size() - 1);
        array.reportArray(result);
        return value;
    }

    @Override
    public String toString() {
        return array + ", size: " + size();
    }

    public static void main(String[] args){
        Result result1 = new StudentResult();
        RingQueue ringQueue = new RingQueue(3, 4,result1);
        System.out.println(ringQueue);
        for(int i = 1; i < 5; i++){
            ringQueue.pushBack(i);
            System.out.println(ringQueue);
        }

        for(int i = 0; i < 3; i++){
            System.out.println(ringQueue.popFront());
        }

        for(int i = 5; i < 7; i++){
            ringQueue.pushBack(i);
            System.out.println(ringQueue);
        }

        System.out.println(ringQueue.popFront());

        for(int i = 7; i < 9; i++){
            ringQueue.pushBack(i);
            System.out.println(ringQueue);
        }
    }
}
