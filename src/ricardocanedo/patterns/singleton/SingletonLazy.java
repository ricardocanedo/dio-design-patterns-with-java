package ricardocanedo.patterns.singleton;

/**
 * Singleton pattern with lazy initialization.
 * 
 * @author Ricardo Canedo (ricardocanedo)
 */

public class SingletonLazy {

    private static SingletonLazy instance;
    
    // Private constructor to prevent instantiation. We have only one instance.
    private SingletonLazy() {
        super();
    }

    public static SingletonLazy getInstance() {
        if (instance == null) {
            instance = new SingletonLazy();
        }

        return instance;
    }
}