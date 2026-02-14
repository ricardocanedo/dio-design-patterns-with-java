import ricardocanedo.testpatterns.FacadeTest;
import ricardocanedo.testpatterns.SingletonTest;
import ricardocanedo.testpatterns.StrategyTest;

/**
 * Main class to run the tests for different design patterns.
 * 
 * instructions:
 * - Uncomment the test you want to run.
 */

public class App {
    public static void main(String[] args) throws Exception {
        // Singleton Pattern Test
        // SingletonTest.goTestSingleton();

        // Strategy Pattern Test
        // StrategyTest.goTestStrategy();

        // Facade Pattern Test
        FacadeTest.goTestFacade();
    }
}
