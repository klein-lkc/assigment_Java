package ID_27226.Q1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Admission extends Patient{
   private LocalDate admissionDate=LocalDate.now();
   private int roomNumber;
   private double roomCharges;

    public Admission(int id, LocalDate createdDate, LocalDate updatedDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String doctorName, String specialisation, String doctorEmail, String phone, String nurseName, String shift, int yearsOfExperience, String patientName, int age, String gender, String contactNumber, LocalDate admissionDate, int roomNumber, double roomCharges) throws hopitalDataException{
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialisation, doctorEmail, phone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber);
        if (admissionDate == null || admissionDate.isBefore(LocalDate.now())) {
            throw new hopitalDataException("Admission date cannot be null or in the past");
        }

        if (roomNumber <= 0) {
            throw new hopitalDataException("Room number must be positive");
        }

        if (roomCharges <= 0) {
            throw new hopitalDataException("Room charges must be positive");
        }

        this.admissionDate = admissionDate;
        this.roomNumber = roomNumber;
        this.roomCharges = roomCharges;
    }


    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public double getRoomCharges() {
        return roomCharges;
    }

    public void setRoomCharges(double roomCharges) {
        this.roomCharges = roomCharges;
    }
}
