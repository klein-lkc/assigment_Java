package ID_27226.Q7;

import java.time.LocalDate;
import java.util.Scanner;

        public class Main {
            public static void main(String[] args) throws realEstateException {
                Scanner lkc = new Scanner(System.in);

                System.out.println("\nIf you enter an incorrect value, you will have to start over from the beginning, so be careful what you enter.");
                System.out.println("We'll show you at the end where you made the mistake.");
                System.out.println("best wishes\n");

                System.out.println("Enter entity id:");
                int id = lkc.nextInt();
                LocalDate createdDate = LocalDate.now();
                LocalDate updatedDate = LocalDate.now();
                lkc.nextLine();

                System.out.println("Agency name:");
                String agencyName = lkc.nextLine();
                System.out.println("Location:");
                String location = lkc.nextLine();
                System.out.println("Agency phone (10 digits):");
                String phone = lkc.nextLine();

                System.out.println("Agent name:");
                String agentName = lkc.nextLine();
                System.out.println("Agent email:");
                String agentEmail = lkc.nextLine();
                System.out.println("Agent license number:");
                String licenseNumber = lkc.nextLine();

                System.out.println("Property code:");
                String propertyCode = lkc.nextLine();
                System.out.println("Property type:");
                String propertyType = lkc.nextLine();
                System.out.println("Property price:");
                double price = lkc.nextDouble();

                lkc.nextLine();
                System.out.println("Seller name:");
                String sellerName = lkc.nextLine();
                System.out.println("Seller contact:");
                String sellerContact = lkc.nextLine();

                System.out.println("Buyer name:");
                String buyerName = lkc.nextLine();
                System.out.println("Buyer email:");
                String buyerEmail = lkc.nextLine();


                LocalDate agreementDate = LocalDate.now();
                System.out.println("Agreement terms:");
                String terms = lkc.nextLine();

                System.out.println("Payment amount:");
                double paymentAmount = lkc.nextDouble();

                LocalDate paymentDate = LocalDate.now();

                System.out.println("Commission rate (%):");
                double commissionRate = lkc.nextDouble();

                RealEstateRecord record = new RealEstateRecord(
                        id, createdDate, updatedDate,
                        agencyName, location, phone,
                        agentName, agentEmail, licenseNumber,
                        propertyCode, propertyType, price,
                        sellerName, sellerContact,
                        buyerName, buyerEmail,
                        agreementDate, terms,
                        paymentAmount, paymentDate,
                        commissionRate
                );

                double commissionAmount = record.calculateCommission(price, commissionRate);
                System.out.println("OUTPUT Q7| ID:27227\n");
                System.out.println("---------------Real Estate Management System-----------------");
                System.out.println("--------------------------------------------------");
                System.out.println("Real Estate Summary");
                System.out.println("Agency: " + agencyName + " | Agent: " + agentName);
                System.out.println("Property: " + propertyCode + " | Type: " + propertyType);
                System.out.println("Price: " + price);
                System.out.println("Commission rate: " + commissionRate + "%");
                System.out.println("Commission amount: " + commissionAmount);
                System.out.println("Buyer: " + buyerName + " | Seller: " + sellerName);
                System.out.println("--------------------------------------------------");


            }
        }


