import Counters.Counter;

public class Main {
    public static void main(String[] args) {

        ///  Encapsulation :- Wrapping the implementation of the data numbers & methods in a class like getter and setter

        Counter counter = new Counter(7);
        System.out.println(counter.getCount());
        counter.increaseCountBy(9);
        System.out.println(counter.getCount());
    }
}
