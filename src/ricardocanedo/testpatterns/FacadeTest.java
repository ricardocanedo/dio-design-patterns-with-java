package ricardocanedo.testpatterns;

import ricardocanedo.patterns.facade.ClientMigrateFacade;

public class FacadeTest {

    public static void goTestFacade() {
        ClientMigrateFacade clientMigrate = new ClientMigrateFacade();
        clientMigrate.saveClient("Ricardo Canedo", "12345");
    }
}
