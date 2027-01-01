import Shapes.Circle;
import Shapes.Rectangle;
import Shapes.Shape;
import Shapes.Square;

public class Main {
    public static void main(String[] args) {
        ///  PolyMorphism: many ways to represent

        Shape shape = new Shape();
        Circle circle = new Circle();
        Rectangle rectangle = new Rectangle();
        Square square = new Square();

        /**
         Types of PolyMorphism:
         1. Compile Time / Static PolyMorphism:
         It is achieved by method overloading... (same name of method by types of argument and return type is different)


         2.RunTime / Dynamic PolyMorphism
         It is achieved by method overriding
         (We create a reference variable of the superclass type and assign it an object of the subclass. This is also called upcasting.)
         => Dynamic Method Dispatch : Java determines which version of method to run with the help of constructor to execute at runtime
         // This is called Late Binding

         If a method is made final then it is not allowed to override (Early Binding)
         // If a class is made final then it will not be allowed to extend

         // Static methods can be inherited but cannot be overridden as static methods does not depend on object as Override depend on Object



         */
    }
}
