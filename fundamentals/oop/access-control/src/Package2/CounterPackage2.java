package Package2;

import Package1.CounterPackage1;

public class CounterPackage2 {
    /// Different Package
    ///  Without subclass
    public static void main(String[] args) {

        CounterPackage1 counterPackage1 = new CounterPackage1(0);

        System.out.println(counterPackage1.getCount());
        counterPackage1.setCount(5); /// public method accessed
        // counterPackage1.count;
        /// private cannot be accessed
        // counterPackage1.print2();
        /// no modifier cannot be accessed
        // counterPackage1.print();
        ///  protected can't be accessed

    }
}
