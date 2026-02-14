package ricardocanedo.patterns.facade.subsystem1;

public class CrmService {
    // avoid instantiation of this class
    private CrmService() {
        super();
    }

    public static void saveClient(String name, String zipCode, String country, String city, String state) {
        System.out.println("Client saved in CRM: " + name + ", " + zipCode + ", " + country + ", " + city + ", " + state);
    }
}
