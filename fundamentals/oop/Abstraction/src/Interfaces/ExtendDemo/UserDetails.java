package Interfaces.ExtendDemo;

public interface UserDetails extends Auth {
    String profileDetails();

    @Override
    default void login() {
        System.out.println("Login Accepted");
    }
}
