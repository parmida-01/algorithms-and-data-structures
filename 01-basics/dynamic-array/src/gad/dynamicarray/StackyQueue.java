package gad.dynamicarray;

public class StackyQueue implements Queue {
    private DynamicStack first;
    private DynamicStack second;

    public StackyQueue(int growthFactor, int maxOverhead, Result firstResult, Result secondResult) {
        first = new DynamicStack(growthFactor, maxOverhead, firstResult);
        second = new DynamicStack(growthFactor, maxOverhead, secondResult);
    }

    @Override
    public int size() {
        return first.size() + second.size();
    }

    @Override
    public void pushBack(int value) {
        first.pushBack(value);
    }

    @Override
    public int popFront() {
        if(size() == 0) throw new IllegalArgumentException("ERROR there is nothing to be popped.");
        if(!second.isEmpty()) return second.popBack();
        while(!first.isEmpty()){
            second.pushBack(first.popBack());
        }
       return second.popBack();
    }

    @Override
    public String toString() {
        return first + ", " + second;
    }

    public static void main(String[] args){
        Result result1 = new StudentResult();
        Result result2 = new StudentResult();
        StackyQueue stackyQueue = new StackyQueue(3, 4, result1, result2);
        for(int i = 1; i < 5; i++){
            stackyQueue.pushBack(i);
            System.out.println(stackyQueue);
        }
        for(int i = 0; i < 3; i++){
            System.out.println(stackyQueue.popFront());
            System.out.println(stackyQueue);
        }

        for(int i = 5; i < 7; i++){
            stackyQueue.pushBack(i);
            System.out.println(stackyQueue);
        }

        for(int i = 0; i < 2; i++){
            System.out.println(stackyQueue.popFront());
            System.out.println(stackyQueue);
        }

    }
}
