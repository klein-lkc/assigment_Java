package ID_27226.Q1;

import java.time.LocalDate;

public class Doctor extends Department {
   private String doctorName;
   private String specialisation;
   private String doctorEmail;
   private String phone;

    public Doctor(int id, LocalDate createdDate, LocalDate updatedDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String doctorName, String specialisation, String doctorEmail, String phone) throws hopitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode);
        if(specialisation== null || specialisation.isEmpty()) {
            throw new hopitalDataException("invalid information specialisation ,dpctor email or phone");
        }
        if (!doctorEmail.matches("^[a-zA-Z0-9._-]+@gmail\\.com$") || !(phone.matches("^[0-9]{10}") && phone.startsWith("07")))
            throw new hopitalDataException("invalid doctor email or phone");
        this.doctorName = doctorName;
        this.specialisation = specialisation;
        this.doctorEmail = doctorEmail;
        this.phone = phone;
    }



    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getSpecialisation() {
        return specialisation;
    }

    public void setSpecialisation(String specialisation) {
        this.specialisation = specialisation;
    }

    public String getDoctorEmail() {
        return doctorEmail;
    }

    public void setDoctorEmail(String doctorEmail) {
        this.doctorEmail = doctorEmail;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
