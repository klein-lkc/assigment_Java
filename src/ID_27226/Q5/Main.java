package ID_27226.Q5;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.Scanner;

        public class Main {
            public static void main(String[] args) throws vehicleRentalException {
                Scanner lkc = new Scanner(System.in);

                System.out.println("\nIf you enter an incorrect value, you will have to start over from the beginning, so be careful what you enter.");
                System.out.println("We'll show you at the end where you made the mistake.");
                System.out.println("best wishes\n");

                System.out.println("Enter entity id:");
                int id = lkc.nextInt();
                LocalDate createdDate = LocalDate.now();
                LocalDate updatedDate = LocalDate.now();
                lkc.nextLine();

                System.out.println("Company name:");
                String companyName = lkc.nextLine();
                System.out.println("Company address:");
                String address = lkc.nextLine();
                System.out.println("Company phone number (10 digits):");
                String companyPhone = lkc.nextLine();

                System.out.println("Branch name:");
                String branchName = lkc.nextLine();
                System.out.println("Branch location code:");
                String locationCode = lkc.nextLine();

                System.out.println("Vehicle type:");
                String vehicleType = lkc.nextLine();
                System.out.println("Registration number:");
                String registrationNumber = lkc.nextLine();
                System.out.println("Daily rate:");
                double dailyRate = lkc.nextDouble();
                lkc.nextLine();

                System.out.println("Customer name:");
                String customerName = lkc.nextLine();
                System.out.println("License number:");
                String licenseNumber = lkc.nextLine();
                System.out.println("Contact number:");
                String contactNumber = lkc.nextLine();


                LocalDate rentalDate = LocalDate.now();
                LocalDate returnDate = LocalDate.now();
                System.out.println("Number of rental days:");
                int rentalDays = lkc.nextInt();

                System.out.println("Rental charge:");
                double rentalCharge = lkc.nextInt();
                System.out.println("Penalty charge:");
                double penaltyCharge = lkc.nextDouble();
                lkc.nextLine();

                System.out.println("Payment mode:");
                String paymentMode = lkc.nextLine();
                System.out.println("Transaction ID:");
                String transactionId = lkc.nextLine();

                // Create final record
                RentalRecord record = new RentalRecord(
                        id, createdDate, updatedDate,
                        companyName, address, companyPhone,
                        branchName, locationCode,
                        vehicleType, registrationNumber, dailyRate,
                        customerName, licenseNumber, contactNumber,
                        rentalDate, returnDate, rentalDays,
                        rentalCharge, penaltyCharge,
                        paymentMode, transactionId
                );

                double total = record.calculateTotalCharge(rentalCharge, penaltyCharge);

                System.out.println("OUTPUT Q5| ID:27226\n");
                System.out.println("--------------- Vehicle Rental System----------------");
                System.out.println("--------------------------------------------------");
                System.out.println("Rental Summary");
                System.out.println("Company: " + companyName + " | Branch: " + branchName);
                System.out.println("Customer: " + customerName + " | License: " + licenseNumber);
                System.out.println("Vehicle: " + vehicleType + " | Reg: " + registrationNumber);
                System.out.println("Rental days: " + rentalDays);
                System.out.println("Rental charge: " + rentalCharge);
                System.out.println("Penalty charge: " + penaltyCharge);
                System.out.println("Total charge: " + total);
                System.out.println("Payment mode: " + paymentMode + " | Transaction ID: " + transactionId);
                System.out.println("--------------------------------------------------");

            }
        }


