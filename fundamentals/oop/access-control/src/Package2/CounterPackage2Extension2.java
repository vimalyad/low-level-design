package Package2;

import Package1.CounterPackage1;

public class CounterPackage2Extension2 extends CounterPackage1 {
    /// Different Package
    /// Subclass
    public CounterPackage2Extension2(int count) {
        super(count);
    }

    public static void main(String[] args) {
        CounterPackage2Extension2 counterPackage2Extension2 = new CounterPackage2Extension2(5);


        counterPackage2Extension2.print(); /// accessed protected method

        // counterPackage2Extension2.print2();
        /// unable to access no modifier

        counterPackage2Extension2.setCount(8);
        /// accessed public


        // counterPackage2Extension2.count;
        /// private cannot be accessed

    }

}
