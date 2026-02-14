import ricardocanedo.patterns.singleton.SingletonEager;
import ricardocanedo.patterns.singleton.SingletonLazy;

public class App {
    public static void main(String[] args) throws Exception {
        goSingleton();
    }

    private static void printEmptyLine() {
        System.out.println("");
    }
    
    private static void printSeparator() {
        System.out.println("\n----------------------------\n");
    }

    private static void goSingleton() {
        // Test SingletonEager
        printEmptyLine();
        SingletonEager eagerInstance1 = SingletonEager.getInstance();
        SingletonEager eagerInstance2 = SingletonEager.getInstance();
        System.out.println("SingletonEager instances 1: " + eagerInstance1);
        System.out.println("SingletonEager instances 2: " + eagerInstance2);
        System.out.println("Are both SingletonEager instances the same? " + (eagerInstance1 == eagerInstance2));
        printSeparator();

        // Test SingletonLazy
        SingletonLazy lazyInstance1 = SingletonLazy.getInstance();
        SingletonLazy lazyInstance2 = SingletonLazy.getInstance();
        System.out.println("SingletonLazy instances 1: " + lazyInstance1);
        System.out.println("SingletonLazy instances 2: " + lazyInstance2);
        System.out.println("Are both SingletonLazy instances the same? " + (lazyInstance1 == lazyInstance2));
        printSeparator();

        // Test SingletonLazyHolder
        ricardocanedo.patterns.singleton.SingletonLazyHolder lazyHolderInstance1 = ricardocanedo.patterns.singleton.SingletonLazyHolder.getInstance();
        ricardocanedo.patterns.singleton.SingletonLazyHolder lazyHolderInstance2 = ricardocanedo.patterns.singleton.SingletonLazyHolder.getInstance();
        System.out.println("SingletonLazyHolder instances 1: " + lazyHolderInstance1);
        System.out.println("SingletonLazyHolder instances 2: " + lazyHolderInstance2);
        System.out.println("Are both SingletonLazyHolder instances the same? " + (lazyHolderInstance1 == lazyHolderInstance2));
        printSeparator();
    }
}
