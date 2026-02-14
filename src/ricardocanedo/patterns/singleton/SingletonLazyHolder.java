package ricardocanedo.patterns.singleton;

/**
 * Singleton pattern with lazy initialization using the Initialization-on-demand holder idiom.
 * 
 * The advantage of this approach is that it is thread-safe without requiring synchronized blocks.
 * It leverages the class loader mechanism to ensure that the instance is created only when the getInstance method is called.
 * 
 * @author Ricardo Canedo (ricardocanedo)
 */

public class SingletonLazyHolder {

    private static class InstanceHolder {
        public static final SingletonLazyHolder INSTANCE = new SingletonLazyHolder();
    }
    
    // Private constructor to prevent instantiation. We have only one instance.
    private SingletonLazyHolder() {
        super();
    }

    public static SingletonLazyHolder getInstance() {
        return InstanceHolder.INSTANCE;
    }
}