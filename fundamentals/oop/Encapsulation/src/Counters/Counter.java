package Counters;

public class Counter {

    private int count;

    public Counter(int count) {
        this.count = count;
    }

    ///  Here by using getter and setters we are not allowing users to get the direct references of the attributes
    /// Similarly we can private those methods which are not relevant for my User to know
    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void increaseCountBy(int count) {
        this.count += count;
    }

    public void decreaseCountBy(int count) {
        this.count -= count;
    }
}
