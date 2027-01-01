package package2;

import Interfaces.Engine;

public class Car {

    private final CDPlayer cdPlayer;
    private Engine engine;

    public Car() {
        this.engine = new PowerEngine();
        this.cdPlayer = new CDPlayer();
    }

    public void start() {
        engine.start();
    }

    public void stop() {
        engine.stop();
    }

    public void accelerate() {
        engine.accelerate();
    }

    public void startMusic() {
        cdPlayer.start();
    }

    public void stopMusic() {
        cdPlayer.stop();
    }

    public void upgradeEngine() {
        System.out.println("Upgraded the Engine");
        engine = new ElectricEngine();
    }

}
