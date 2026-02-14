package ricardocanedo.patterns.facade.subsystem2;

public class ZipCodeApi {

    private static ZipCodeApi instance = new ZipCodeApi();
    
    // Private constructor to prevent instantiation. We have only one instance.
    private ZipCodeApi() {
        super();
    }

    public static ZipCodeApi getInstance() {
        return instance;
    }

    public String recoverCountry(String zipCode) {
        return "Brazil";
    }

    public String recoverCity(String zipCode) {
        return "São Paulo";
    }

    public String recoverState(String zipCode) {
        return "SP";
    }
}
