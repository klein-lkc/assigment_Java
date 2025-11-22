package ID_27226.Q1;

import java.time.LocalDate;

public class Bill extends Treatment {
   private double doctorFee;
   private double medecineCost;
   private double totalBill;

    public Bill(int id, LocalDate createdDate, LocalDate updatedDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String doctorName, String specialisation, String doctorEmail, String phone, String nurseName, String shift, int yearsOfExperience, String patientName, int age, String gender, String contactNumber, LocalDate admissionDate, int roomNumber, double roomCharges, String diagnosis, String treatmentGiven, double treatmentCost, double doctorFee, double medecineCost, double totalBill) throws hopitalDataException{
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialisation, doctorEmail, phone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber, admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost);
        if (doctorFee < 0) {
            throw new hopitalDataException("Doctor fee cannot be negative");
        }
        if (medecineCost < 0) {
            throw new hopitalDataException("Medicine cost cannot be negative");
        }

        this.doctorFee = doctorFee;
        this.medecineCost = medecineCost;
        this.totalBill = totalBill;
    }


    public double getDoctorFee() {
        return doctorFee;
    }

    public void setDoctorFee(double doctorFee) {
        this.doctorFee = doctorFee;
    }

    public double getMedecineCost() {
        return medecineCost;
    }

    public void setMedecineCost(double medecineCost) {
        this.medecineCost = medecineCost;
    }

    public double getTotalBill() {
        return totalBill;
    }

    public void setTotalBill(double totalBill) {
        this.totalBill = totalBill;
    }
}
