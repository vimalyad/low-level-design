package package2;

import Interfaces.Engine;

public class PowerEngine implements Engine {

    @Override
    public void start() {
        System.out.println("Starting the Power Engine");
    }

    @Override
    public void stop() {
        System.out.println("Stoping the Power Engine");
    }

    @Override
    public void accelerate() {
        System.out.println("Accelerating the Power Engine");
    }
}
