package Interfaces.ExtendDemo;

public interface Auth {
    static void staticExampleMethod() {
        System.out.println("Hi I am static method...");
    }

    ///  If there are n methods in interface then we need to implement all of them to the class in which I am using so
    /// we can create default behaviours to automatically acts to remove the headache of implementations
    default void login() {
        System.out.println("Login Attempt");
    }
}
