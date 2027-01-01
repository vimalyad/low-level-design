package Singleton;

public class Singleton {
    ///  Not allowing the user to create multiple objects , referring to same object when each time is called....
    private Singleton() {
    }

    private static Singleton instance;

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
