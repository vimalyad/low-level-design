package Package1;

public class CounterPackage1 {
    private int count;

    ///  private methods and attributes can only be used in the same class

    public CounterPackage1(int count) {
        this.count = count;
    }

    public CounterPackage1() {
    }

    public int getCount() {
        return count;
    }

    ///  public methods and attributes can be accessed from anywhere in the world through imports

    public void setCount(int count) {
        this.count = count;
    }

    protected void print() {
        System.out.println("Accessed protected method");
    }

    ///  Protected can be accessed in same class , same package , same package subclass , different package subclass

    void print2() {
        System.out.println("Accessed no modifier method");
    }
    /// No modifiers can be accessed in same class , same package , same package subclass only
}
