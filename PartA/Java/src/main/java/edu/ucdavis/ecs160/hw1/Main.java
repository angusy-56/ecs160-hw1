package edu.ucdavis.ecs160.hw1;

public class Main {
    public static void main(String[] args) {
        Configuration config1 = Configuration.getInstance();
        Configuration config2 = Configuration.getInstance();

        System.out.println("config1 identity: " + Integer.toHexString(System.identityHashCode(config1)));
        System.out.println("config2 identity: " + Integer.toHexString(System.identityHashCode(config2)));
        assert config1 == config2;

        System.out.println("All assertions passed");
    }
}
