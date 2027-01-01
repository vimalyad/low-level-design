public class Student {
    // Class is a named group of attributes and methods
    // Logical construct
    // BluePrint/template that does not exist , their instances exist
    // Suppose there is rule that a car should have 4 tyres , engine , seats
    // Maruti Suzuki is an instance of Car class following those rules with their own properties
    public int rollNo;
    public String name;
    public float mark;

    // constructor: special type of function to instantiate
    // constructor overloading: Having more than one constructor
    public Student(int rollNo, String name, float mark) {
        // this keyword is used to access the current object
        this.rollNo = rollNo;
        this.name = name;
        this.mark = mark;
    }

    // It is by default constructor works only if you do not have any constructor
    public Student() {

    }
    /*
    Properties of an object:
    1. State : It tells us about the current attributes / characteristics of that object at a specific time
    2. Behaviour: It tells us the actions / operations that can be performed on it
    3. Identity: It is like the memory address of the object that distinguishes between different object (even if they have same attributes)
     */



    /*
    new KeyWord:
    1. It creates an object () with physical address (dynamically allocated by JVM)
     */

    /*
    this keyWord:
    1. it is used to access the current objects attributes and methods
    2. It can also be used to call other constructors like this();
     */


    /*
    Wrapper classes are used when we want to use the primitive data types as object giving us more functions/methods to work with
     */

    /*
    Final keyword :
    1. It is used when we do not want the value of the primitive data types to be modified
    2. But in object the reference can't be changed but values can be changed (Reassign is not allowed)
     */


    /*
    Garbage Collector:
    1. We can tell garbage collector what to do when the object is destroyed or taken away by garbage collector

    @Override
    protected void finalize(){
        System.out.println("Destroyed object");
    }
     */
}
