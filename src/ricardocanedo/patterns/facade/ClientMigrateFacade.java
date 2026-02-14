package ricardocanedo.patterns.facade;

import ricardocanedo.patterns.facade.subsystem1.CrmService;
import ricardocanedo.patterns.facade.subsystem2.ZipCodeApi;

public class ClientMigrateFacade {
    // Simulate the client migration process, which involves multiple subsystems (CRM, Zipcode API, etc.)

    public void saveClient(String name, String zipCode) {
        String country = ZipCodeApi.getInstance().recoverCountry(zipCode);
        String city = ZipCodeApi.getInstance().recoverCity(zipCode);
        String state = ZipCodeApi.getInstance().recoverState(zipCode);

        CrmService.saveClient(name, zipCode, country, city, state);
    } 
}
