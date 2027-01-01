import package1.class1;
import package2.class2;
import staticExample.Human;

public class Main {
    // Packages are containers of classes
    public static void main(String[] args) {


        class1 class1 = new class1();
        class2 class2 = new class2();
        class2.greeting();
        class1.greeting();
        // class1.greeting2(); not accessible (private)

        Human human1 = new Human(21, 0, false, "Vimal");
        Human human2 = new Human(21, 0, false, "Aryen");
        System.out.println(Human.population);
        Human.greet(human1);
        Human.greet();
    }
}
