package ID_27226.Q1;

import java.time.LocalDate;

public class HospitalRecord extends Bill {


    public HospitalRecord(int id, LocalDate createdDate, LocalDate updatedDate, String hospitalName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String doctorName, String specialisation, String doctorEmail, String phone, String nurseName, String shift, int yearsOfExperience, String patientName, int age, String gender, String contactNumber, LocalDate admissionDate, int roomNumber, double roomCharges, String diagnosis, String treatmentGiven, double treatmentCost, double doctorFee, double medecineCost, double totalBill) throws hopitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialisation, doctorEmail, phone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber, admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost, doctorFee, medecineCost, totalBill);
    }


    public double generateBill(){
        double Totalamount = getRoomCharges()+getTreatmentCost()+
                getMedecineCost()+getDoctorFee();
        return Totalamount;
    }
}
