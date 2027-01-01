package package2;

import Interfaces.Media;

public class CDPlayer implements Media {
    public void start() {
        System.out.println("Started the Music player");
    }

    public void stop() {
        System.out.println("Stopped the Music Player");
    }
}
