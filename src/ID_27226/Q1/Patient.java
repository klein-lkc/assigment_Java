package ID_27226.Q1;

import java.time.LocalDate;

public class Patient extends Nurse {
    private String patientName;
    private int age;
    private String gender;
    private String contactNumber;

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public Patient(int id, LocalDate createdDate, LocalDate updatedDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String doctorName, String specialisation, String doctorEmail, String phone, String nurseName, String shift, int yearsOfExperience, String patientName, int age, String gender, String contactNumber) throws hopitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialisation, doctorEmail, phone, nurseName, shift, yearsOfExperience);
        if (!gender.equalsIgnoreCase("male") && !gender.equalsIgnoreCase("female") || age <= 0 ){
            throw new hopitalDataException("Invalid Gender or age");
        }
        if (patientName == null || !patientName.matches("^[a-zA-Z]*$")){
            throw new hopitalDataException("invalid patient name");
        }
        if (address == null || address.isBlank()|| !address.matches("^[a-zA-Z]*$")){
            throw new hopitalDataException("invalid address");
        }
        if (contactNumber == null || !contactNumber.matches("^[0-9]{10}$") || !contactNumber.startsWith("07")) {
            throw new hopitalDataException("invalid phone");
        }
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;



    }
}