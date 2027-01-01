package Package1;

public class CounterPackage1Extension extends CounterPackage1 {

    ///  Same Package
    ///  Subclass
    public CounterPackage1Extension(int count) {
        super(count);
    }

    public static void main(String[] args) {
        CounterPackage1Extension counterPackage1Extension = new CounterPackage1Extension(4);
        counterPackage1Extension.print();  /// accessed protected method
        counterPackage1Extension.print2(); /// accessed no modifier method
        counterPackage1Extension.setCount(2); /// public accessed
        // counterPackage1Extension.count;
        /// Private cannot be accessed


        /// Without subclass

        CounterPackage1 counterPackage1 = new CounterPackage1(0);
        // counterPackage1.count;
        /// Private cannot be accessed
        counterPackage1.setCount(1); /// public accessed
        counterPackage1.print(); /// protected accessed
        counterPackage1.print2(); /// no modifier accessed
    }

}
