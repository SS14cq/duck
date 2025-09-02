package test;

import duck.*;
import flybehavior.FlyRocketPowered;

public class DuckSimulator {
    public static void main(String[] args) {
        System.out.println("\n---- Mallard Duck ----");
        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performFly();
        mallard.performQuack();

        System.out.println("\n---- Rubber Duck ----");
        Duck rubber = new RubberDuck();
        rubber.display();
        rubber.performFly();
        rubber.performQuack();

        System.out.println("\n---- Decoy Duck ----");
        Duck decoy = new DecoyDuck();
        decoy.display();
        decoy.performFly();
        decoy.performQuack();

        System.out.println("\n---- Red Head Duck ----");
        Duck redHead = new RedHeadDuck();
        redHead.display();
        redHead.performFly();
        redHead.performQuack();

        System.out.println("\n---- Cambiando comportamiento dinamicamente ----");
        decoy.setFlyBehavior(new FlyRocketPowered());
        decoy.performFly();
    }
}
