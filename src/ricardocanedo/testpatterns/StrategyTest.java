package ricardocanedo.testpatterns;

import ricardocanedo.patterns.strategy.AggressiveBehaviour;
import ricardocanedo.patterns.strategy.Behaviour;
import ricardocanedo.patterns.strategy.DefensiveBehaviour;
import ricardocanedo.patterns.strategy.NormalBehaviour;
import ricardocanedo.patterns.strategy.Robot;

public class StrategyTest {

    public static void goTestStrategy() {
        Behaviour defensiveBehaviour = new DefensiveBehaviour();
        Behaviour normalBehaviour = new NormalBehaviour();
        Behaviour aggressiveBehaviour = new AggressiveBehaviour();

        Robot robot = new Robot();

        printMenu();

        // user moves robot with options
        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
            while (true) {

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
                        printMenu();
                        continue;
                }

                robot.move();
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nChoose a behaviour for the robot:");
        System.out.println("1 - Defensive");
        System.out.println("2 - Normal");
        System.out.println("3 - Aggressive");
        System.out.println("0 - Exit\n");
    }
}
