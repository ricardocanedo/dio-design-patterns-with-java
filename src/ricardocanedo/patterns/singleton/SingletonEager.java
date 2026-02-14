package ricardocanedo.patterns.singleton;

/**
 * Singleton pattern with eager initialization.
 * 
 * @author Ricardo Canedo (ricardocanedo)
 */

public class SingletonEager {

    private static SingletonEager instance = new SingletonEager();
    
    // Private constructor to prevent instantiation. We have only one instance.
    private SingletonEager() {
        super();
    }

    public static SingletonEager getInstance() {
        return instance;
    }
}