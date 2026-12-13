package gad.dynamicarray;

public class DynamicStack implements Stack {
    private DynamicArray array;
    private Result result;
    private Interval interval = Interval.EmptyInterval.getEmptyInterval();

    public DynamicStack(int growthFactor, int maxOverhead, Result result) {
        array = new DynamicArray(growthFactor, maxOverhead);
        this.result = result;
    }

    @Override
    public int size() {
        if(interval.isEmpty()) return 0;
        return interval.getTo() + 1;
    }


    @Override
    public void pushBack(int value) {
        array.reportUsage(interval, size() +1);
        array.set(size(), value);
        interval = new Interval.NonEmptyInterval(0, size());
        array.reportArray(result);
    }

    @Override
    public int popBack() {
        int big = size();
      if(big == 0) throw new IndexOutOfBoundsException("Error. there is nothing to be popped.");
      int value = array.get(big- 1);
      if(big == 1){
          interval = Interval.EmptyInterval.getEmptyInterval();
      }else{
          interval = new Interval.NonEmptyInterval(0, big - 2);
      }
      array.reportUsage(interval, big - 1);
      array.reportArray(result);
      return value;
    }

    @Override
    public String toString() {
        return array + ", length: " + size();
    }

    public static void main(String[] args) {
        DynamicStack stack = new DynamicStack(3, 4, new StudentResult());
        System.out.println("Anfang: " + stack.toString());
        stack.pushBack(1);
        System.out.println("pushBack(1): " + stack.toString());
        stack.pushBack(2);
        System.out.println("pushBack(2): " + stack.toString());
        stack.pushBack(3);
        System.out.println("pushBack(3): " + stack.toString());
        stack.pushBack(4);
        System.out.println("pushBack(4): " + stack.toString());
        int r = stack.popBack();
        System.out.println("popBack(): " + stack.toString() + "Ruckgabe: "+ r);
        stack.pushBack(5);
        System.out.println("pushBack(5): " + stack.toString());
        r = stack.popBack();
        System.out.println("popBack(): " + stack.toString() + "Ruckgabe: "+ r);

        r = stack.popBack();
        System.out.println("popBack(): " + stack.toString() + "Ruckgabe: "+ r);
    }

}
