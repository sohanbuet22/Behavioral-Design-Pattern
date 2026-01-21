public class Main {
    public static void main(String[] args) {
        Duck mallard = new MallarDuck();
        mallard.performFly();
        mallard.performQuack();
        System.out.println();

        Duck rubberDuck = new RubberDuck();
        rubberDuck.performFly();
        rubberDuck.performQuack();
        System.out.println();

        rubberDuck.setFlyBehavior(new FlyWithRocket());
        rubberDuck.performFly();
        rubberDuck.performQuack();

    }
}
