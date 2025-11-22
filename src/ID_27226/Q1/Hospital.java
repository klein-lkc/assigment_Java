package ID_27226.Q1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Hospital extends Entity {
  private String hospitalName;
  private String Address;
  private String phoneNumber;
  private String email;

    public Hospital(int id, LocalDate createdDate, LocalDate updatedDate, String hospitalName, String address, String phoneNumber, String email) throws hopitalDataException {
        super(id, createdDate, updatedDate);
        if (phoneNumber== null || !phoneNumber.matches("^[0-9]{10}$") || !phoneNumber.startsWith("07")){
            throw new hopitalDataException("Invalid Email Address or Phone Number");
        }
        if (email== null || !email.matches("^[a-zA-Z0-9._-]+@gmail\\.com$")){
            throw new hopitalDataException("Invalid Email Address or Phone Number");
        }
        if (hospitalName == null || !hospitalName.matches("^[a-zA-Z]*$")){
            throw new hopitalDataException("Invalid Hospital Name");
        }
        this.hospitalName = hospitalName;
        Address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }



    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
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
