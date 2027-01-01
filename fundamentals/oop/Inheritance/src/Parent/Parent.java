package Parent;

public class Parent {
    public int num;
    public String name;

    public Parent(int num, String name) {
        this.num = num;
        this.name = name;
    }

    public Parent(Parent other) {
        this.num = other.num;
        this.name = other.name;
    }
}
