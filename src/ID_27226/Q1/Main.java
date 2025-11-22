package ID_27226.Q1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws hopitalDataException {
        Scanner lkc=new Scanner(System.in);

        System.out.println("\nIf you enter an incorrect value, you will have to start over from the beginning, so be careful what you enter.");
        System.out.println("We'll show you at the end where you made the mistake.");
        System.out.println("best wishes\n");

        System.out.println("enter the entity id: ");
            int id = lkc.nextInt();

                LocalDate createDate = LocalDate.now();
                LocalDate updatedDate = LocalDate.now();
           lkc.nextLine();

            System.out.println("enter hospital name: ");
            String hosName = lkc.nextLine();

            System.out.println("enter hospital address: ");
            String hosAddress = lkc.nextLine();

            System.out.println("enter hospital phone number: ");
            String hosphoneNumber= lkc.nextLine();

            System.out.println("enter hospital email: ");
            String hosEmail = lkc.nextLine();

            System.out.println("enter department Name: ");
            String deptName = lkc.nextLine();

            System.out.println("enter department Code: ");
            String deptCode = lkc.nextLine();

            System.out.println("doctor Name: ");
            String docName= lkc.nextLine();

            System.out.println("Specialisation: ");
            String spe=lkc.nextLine();

            System.out.println("enter doctor Email: ");
            String docEmail = lkc.nextLine();

            System.out.println("enter doctor Phone Number start with 07: ");
            String docPhone=lkc.nextLine();

            System.out.println("enter Nurse Name: ");
            String nurName= lkc.nextLine();

            System.out.println("enter shift(day or night): ");
            String shiftNurse = lkc.nextLine();

            System.out.println("enter years of experience: ");
            int expYears = lkc.nextInt();
            lkc.nextLine();

            System.out.println("enter patient Name: ");
            String namePatient= lkc.nextLine();

            LocalDate admissionDate = LocalDate.now();

            System.out.println("enter patient age: ");
            int patientAge = lkc.nextInt();
            lkc.nextLine();

            System.out.println("enter patient gender(male or female): ");
            String patientGender = lkc.nextLine();

            System.out.println("enter patient contact Number: ");
            String patientContactNumber = lkc.nextLine();

            System.out.println("enter Room number: ");
            int numRoom = lkc.nextInt();

            System.out.println("enter Room charges: ");
            double charges = lkc.nextDouble();
            lkc.nextLine();

            System.out.println("enter diagnosis: ");
            String diagnosisPatient = lkc.nextLine();

            System.out.println("enter treatment Given: ");
            String treatmentGivenP = lkc.nextLine();

            System.out.println("enter treatment cost: ");
            double treatmentCostP = lkc.nextDouble();

            System.out.println("enter Doctor Fee: ");
            double docFEE = lkc.nextDouble();

            System.out.println("enter medicine Cost: ");
            double medCost=lkc.nextDouble();

        double TOTALbill=0;

        HospitalRecord record = new HospitalRecord(id,createDate,updatedDate,hosName,hosAddress,hosphoneNumber,hosEmail,deptName,deptCode,docName,spe,docEmail,docPhone,nurName,shiftNurse,expYears,namePatient,patientAge,patientGender,patientContactNumber,admissionDate,numRoom,charges,diagnosisPatient,treatmentGivenP,treatmentCostP,docFEE,medCost,TOTALbill);

        double TOTAL=record.generateBill();

        System.out.println("OUTPUT Q1| ID: 27227");
            System.out.println("admission DATE: " +record.getAdmissionDate());
            System.out.println("Name: "+namePatient);
            System.out.println("Age: "+patientAge);
            System.out.println("Gender: "+patientGender);
            System.out.println("Contact Number: "+patientContactNumber);
            System.out.println("hospital name: "+hosName);
            System.out.println("hospital address: "+hosAddress);
            System.out.println("hospital number: "+hosphoneNumber);
            System.out.println("hospital email: "+hosEmail);
            System.out.println("_______________________________________________________________________");
            System.out.println("room charges: "+charges);
            System.out.println("treatement cost: "+treatmentCostP);
            System.out.println("medicine cost: "+medCost);
            System.out.println("doctor fee: "+docFEE);
            System.out.println("final computed Bill: "+TOTAL);



    }
}