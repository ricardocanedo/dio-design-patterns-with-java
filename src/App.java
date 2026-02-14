import ricardocanedo.patterns.singleton.SingletonEager;
import ricardocanedo.patterns.singleton.SingletonLazy;
import ricardocanedo.patterns.strategy.AggressiveBehaviour;
import ricardocanedo.patterns.strategy.Behaviour;
import ricardocanedo.patterns.strategy.DefensiveBehaviour;
import ricardocanedo.patterns.strategy.NormalBehaviour;
import ricardocanedo.patterns.strategy.Robot;

public class App {
    public static void main(String[] args) throws Exception {
        // goSingleton();

        goStrategy();
    }

    private static void goSingleton() {
        // Test SingletonEager
        System.out.println("");
        SingletonEager eagerInstance1 = SingletonEager.getInstance();
        SingletonEager eagerInstance2 = SingletonEager.getInstance();
        System.out.println("SingletonEager instances 1: " + eagerInstance1);
        System.out.println("SingletonEager instances 2: " + eagerInstance2);
        System.out.println("Are both SingletonEager instances the same? " + (eagerInstance1 == eagerInstance2));
        System.out.println("\n----------------------------\n");

        // Test SingletonLazy
        SingletonLazy lazyInstance1 = SingletonLazy.getInstance();
        SingletonLazy lazyInstance2 = SingletonLazy.getInstance();
        System.out.println("SingletonLazy instances 1: " + lazyInstance1);
        System.out.println("SingletonLazy instances 2: " + lazyInstance2);
        System.out.println("Are both SingletonLazy instances the same? " + (lazyInstance1 == lazyInstance2));
        System.out.println("\n----------------------------\n");

        // Test SingletonLazyHolder
        ricardocanedo.patterns.singleton.SingletonLazyHolder lazyHolderInstance1 = ricardocanedo.patterns.singleton.SingletonLazyHolder.getInstance();
        ricardocanedo.patterns.singleton.SingletonLazyHolder lazyHolderInstance2 = ricardocanedo.patterns.singleton.SingletonLazyHolder.getInstance();
        System.out.println("SingletonLazyHolder instances 1: " + lazyHolderInstance1);
        System.out.println("SingletonLazyHolder instances 2: " + lazyHolderInstance2);
        System.out.println("Are both SingletonLazyHolder instances the same? " + (lazyHolderInstance1 == lazyHolderInstance2));
        System.out.println("\n----------------------------\n");
    }

    private static void goStrategy() {
        Behaviour defensiveBehaviour = new DefensiveBehaviour();
        Behaviour normalBehaviour = new NormalBehaviour();
        Behaviour aggressiveBehaviour = new AggressiveBehaviour();

        Robot robot = new Robot();

        // user moves robot with options
        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
            while(true) {
                System.out.println("\nChoose a behaviour for the robot:");
                System.out.println("1 - Defensive");
                System.out.println("2 - Normal");
                System.out.println("3 - Aggressive");
                System.out.println("0 - Exit\n");

                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        robot.setBehaviourStrategy(defensiveBehaviour);
                        break;
                    case 2:
                        robot.setBehaviourStrategy(normalBehaviour);
                        break;
                    case 3:
                        robot.setBehaviourStrategy(aggressiveBehaviour);
                        break;
                    case 0:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        continue;
                }

                robot.move();
            }
        }
    }
}
