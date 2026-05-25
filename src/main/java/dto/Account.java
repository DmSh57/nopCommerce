package dto;

public class Account {

    private final String name;
    private final String phone;
    private final String fax;
    private final String website;
    private final String street;
    private final String type;
    private final String industry;

    public Account(String name,
                   String phone,
                   String fax,
                   String website,
                   String street,
                   String type,
                   String industry) {

        this.name = name;
        this.phone = phone;
        this.fax = fax;
        this.website = website;
        this.street = street;
        this.type = type;
        this.industry = industry;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getFax() {
        return fax;
    }

    public String getWebsite() {
        return website;
    }

    public String getStreet() {
        return street;
    }

    public String getType() {
        return type;
    }

    public String getIndustry() {
        return industry;
    }
}
