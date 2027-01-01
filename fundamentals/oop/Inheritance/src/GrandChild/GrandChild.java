package GrandChild;

import Child.Child;

public class GrandChild extends Child {

    public int num3;

    public GrandChild(int num1, int num2, String name, int num3) {
        super(num1, name, num2);  /// always initialize the super()  or parent class constructor first
        this.num3 = num3;
        // if there are same attribute in child and parent then we can use super.variable_name to access the parent attribute
    }
}
