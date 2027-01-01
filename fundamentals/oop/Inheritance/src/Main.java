import Child.Child;
import Parent.Parent;

public class Main {
    public static void main(String[] args) {

        Parent parent1 = new Parent(5, "parent");
        Child child1 = new Child(6, "child1", 4);


        Parent parent2 = new Child(7, "parent2", 5);
        // System.out.println(parent2.num2);
        ///  We only have access to those attributes to whom my reference variable is referring

        /*
        Child1 child2 = (Child1) parent2;
        System.out.println(child2.num2);
         */
        /// Here we are changing the reference,
        /// and now we are able to refer to attributes which we provided to Parent,
        ///but we were not able to refer

        // Child1 child2 = new Parent(3 , "child3");
        /// We are not able to create a child object using parent's constructor as there are values/attributes that are not initialized


        /**
         Types of Inheritance:
         1. MultiLevel Inheritance:
         When the child classes have their own subclasses then the attributes are injected from top to bottom

         2. Multiple Inheritance:
         It is not supported in Java, because if there are two same attributes on two parent classes
         then it is confusing to choose which one that's why there is interface

         3. Hierarchical Inheritance:
         When a parent class have multiple child or multiple subclasses

         4. Hybrid Inheritance:
         Combination of single and multiple inheritance (not supported in Java)
         **/
    }
}
