package Child;

import Parent.Parent;

public class Child extends Parent {

    public int num2;

    public Child(int num, String name, int num2) {
        super(num, name); /// super is used to call the parent class constructor
        this.num2 = num2;
    }

    public void display() {
        System.out.println("Num1: " + this.num);
        ///  child classes can access the values of the parent class unless they are not private
    }

    public Child(Child other) {
        super(other);
        this.num2 = other.num2;
    }
}
