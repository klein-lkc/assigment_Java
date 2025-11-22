package ID_27226.Q3;

import ID_27226.Q2.schoolManagementException;

import java.time.LocalDate;

public class Company extends Entity{
    private String companyName;
    private String address;
    private String phoneNumber;
    private String email;

    public Company(int id, LocalDate createdDate, LocalDate updatedDate, String companyName, String address, String phoneNumber, String email) throws EmployeeException {
        super(id, createdDate, updatedDate);
        if (!(phoneNumber.matches("^[0-9]{10}$")&& phoneNumber.startsWith("07")) || !email.matches("^[a-zA-Z0-9._-]+@gmail\\.com$")) {
            throw new EmployeeException("invalid input");
        }
        if(!companyName.matches("^[a-zA-Z]*$") || !address.matches("^[a-zA-Z]*$"))
            throw new EmployeeException("invalid input");
        this.companyName = companyName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
