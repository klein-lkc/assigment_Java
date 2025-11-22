package ID_27226.Q2;

import java.time.LocalDate;

public class School extends Entity{
    private String schoolName;
    private String Address;
    private String phoneNumber;
    private String email;

    public School(int id, LocalDate createdDate, LocalDate updatedDate, String schoolName, String address, String phoneNumber, String email) throws schoolManagementException {
        super(id, createdDate, updatedDate);
        if((!phoneNumber.matches("^[0-9]{10}$") && !phoneNumber.startsWith("07") )|| !email.matches("^[a-zA-Z0-9._-]+@gmail\\.com$") ){
            throw new schoolManagementException("Invalid phone number");
        }
        this.schoolName = schoolName;
        Address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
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
