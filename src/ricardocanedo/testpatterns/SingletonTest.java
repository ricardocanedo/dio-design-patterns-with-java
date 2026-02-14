package ricardocanedo.testpatterns;

import ricardocanedo.patterns.singleton.SingletonEager;
import ricardocanedo.patterns.singleton.SingletonLazy;
import ricardocanedo.patterns.singleton.SingletonLazyHolder;

public class SingletonTest {

    public static void goTestSingleton() {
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
        SingletonLazyHolder lazyHolderInstance1 = SingletonLazyHolder.getInstance();
        SingletonLazyHolder lazyHolderInstance2 = SingletonLazyHolder.getInstance();
        System.out.println("SingletonLazyHolder instances 1: " + lazyHolderInstance1);
        System.out.println("SingletonLazyHolder instances 2: " + lazyHolderInstance2);
        System.out.println(
                "Are both SingletonLazyHolder instances the same? " + (lazyHolderInstance1 == lazyHolderInstance2));
        System.out.println("\n----------------------------\n");
    }
}
