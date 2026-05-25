package dto;

public class Contact {

    private final String firstName;
    private final String lastName;
    private final String jobTitle;
    private final String mobile;
    private final String department;
    private final String fax;
    private final String email;
    private final String officePhone;
    private final String description;

    public Contact(String firstName,
                   String lastName,
                   String jobTitle,
                   String mobile,
                   String department,
                   String fax,
                   String email,
                   String officePhone,
                   String description) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.jobTitle = jobTitle;
        this.mobile = mobile;
        this.department = department;
        this.fax = fax;
        this.email = email;
        this.officePhone = officePhone;
        this.description = description;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getMobile() {
        return mobile;
    }

    public String getDepartment() {
        return department;
    }

    public String getFax() {
        return fax;
    }

    public String getEmail() {
        return email;
    }

    public String getOfficePhone() {
        return officePhone;
    }

    public String getDescription() {
        return description;
    }
}
