package staticExample;

public class Human {

    public static String species = "Homo Sapiens";
    /// properties that are common for all objects

    public int age;
    public int salary;
    public boolean married;
    public String name;

    public static int population;

    static {
        ///  The static block runs only once when the first object is created or
        /// when it is loaded inside the memory first time
        System.out.println("Static block ran");
        population = 0;
    }

    public Human(int age, int salary, boolean married, String name) {
        this.age = age;
        this.salary = salary;
        this.married = married;
        this.name = name;
        Human.population++;
        /// this.population will also work as it will be searched in class template and increment
        /// the classes are stored inside the MetaSpace (the computer's system memory) which helps the program significantly
        ///  by reducing the risk of class-related OutOfMemoryError
    }

    public Human() {
    }

    ;

    public void greeting() {
        System.out.println("Greeting from " + name);
    }

    public static void greet(Human human) {
        /// greeting(); the greet() function belongs to objects of this class that's why we cannot access it by static
        human.greeting();
    }

    public static void greet() {
        Human human = new Human();
        human.greeting();
    }

//    @Override
//    protected void finalize() throws Throwable{
//        System.out.println("Object Destroyed");
//    }
}
