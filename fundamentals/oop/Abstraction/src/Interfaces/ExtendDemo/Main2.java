package Interfaces.ExtendDemo;

public class Main2 implements UserDetails {
    public static void main(String[] args) {
        callLogin();
        Auth.staticExampleMethod(); /// We have to call the static methods of the interface using the Interface name itself


        ///  If we are overriding interface methods then we have to make it less or equal to the previous restrictiveness (it can't be more restrict)
    }

    private static void callLogin() {
        Main2 main = new Main2();
        main.login();
    }

    @Override
    public String profileDetails() {
        return "";
    }
}
