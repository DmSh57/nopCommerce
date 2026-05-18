package dto;

public class Contact {

    private String firstName;
    private String lastName;
    private String jobTitle;
    private String mobile;
    private String department;
    private String fax;
    private String email;
    private String officePhone;
    private String description;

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
