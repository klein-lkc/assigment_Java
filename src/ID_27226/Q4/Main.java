package ID_27226.Q4;

import java.time.LocalDate;
import java.util.Scanner;

        public class Main {
            public static void main(String[] args) throws hotelsManagementException {
                Scanner lkc = new Scanner(System.in);

                System.out.println("\nIf you enter an incorrect value, you will have to start over from the beginning, so be careful what you enter.");
                System.out.println("We'll show you at the end where you made the mistake.");
                System.out.println("best wishes\n");

                System.out.println("Enter entity ID:");
                int id = lkc.nextInt();
                LocalDate createdDate = LocalDate.now();
                LocalDate updatedDate = LocalDate.now();
                lkc.nextLine();

                // HOTEL
                System.out.println("Hotel name:");
                String hotelName = lkc.nextLine();
                System.out.println("Hotel address:");
                String hotelAddress = lkc.nextLine();
                System.out.println("Hotel phone number:");
                String hotelPhone = lkc.nextLine();
                System.out.println("Hotel email:");
                String hotelEmail = lkc.nextLine();

                // ROOM
                System.out.println("Room number:");
                int roomNumber = lkc.nextInt();
                lkc.nextLine();
                System.out.println("Room type:");
                String roomType = lkc.nextLine();
                System.out.println("Price per night:");
                double pricePerNight = lkc.nextDouble();

                lkc.nextLine();
                // CUSTOMER
                System.out.println("Customer name:");
                String customerName = lkc.nextLine();
                System.out.println("Customer email:");
                String customerEmail = lkc.nextLine();
                System.out.println("Customer contact number:");
                String customerContact = lkc.nextLine();

                // BOOKING

                LocalDate bookingDate = LocalDate.now();
                LocalDate checkInDate = LocalDate.now();
                LocalDate checkOutDate = LocalDate.now();

                // SERVICE
                System.out.println("Service name:");
                String serviceName = lkc.nextLine();
                System.out.println("Service cost:");
                double serviceCost = lkc.nextDouble();
                lkc.nextLine();

                // PAYMENT
                System.out.println("Payment method:");
                String paymentMethod = lkc.nextLine();
                LocalDate paymentDate =LocalDate.now();

                // BILL
                System.out.println("Room charge:");
                double roomCharge = lkc.nextDouble();
                System.out.println("Service charge:");
                double serviceCharge = lkc.nextDouble();

                // FEEDBACK
                System.out.println("Rating (1–5):");
                int rating = lkc.nextInt();
                lkc.nextLine();
                System.out.println("Comment:");
                String comments = lkc.nextLine();

                double totalBill = 0;

                ReservationRecord record = new ReservationRecord(id,createdDate,updatedDate,hotelName,hotelAddress,hotelPhone,hotelEmail,roomNumber,roomType
                        ,pricePerNight,customerName,customerEmail,customerContact,bookingDate,checkInDate,checkOutDate,serviceName,serviceCost,paymentMethod,paymentDate,roomCharge,serviceCharge,totalBill,rating,comments );

                totalBill = record.generateBill();

                System.out.println("OUTPUT Q4| ID:27226\n");
                System.out.println("--------------Hotel Reservation System----------------");
                System.out.println("--------------------------------------------------");
                System.out.println(" HOTEL RESERVATION SUMMARY ");
                System.out.println("Hotel: " + hotelName + " | Phone: " + hotelPhone);
                System.out.println("Room: " + roomNumber + " | Type: " + roomType + " | Price/night: " + pricePerNight);
                System.out.println("Customer: " + customerName + " | Contact: " + customerContact);
                System.out.println("Booking: " + bookingDate + " | Check-in: " + checkInDate + " | Check-out: " + checkOutDate);
                System.out.println("Service used: " + serviceName + " | Cost: " + serviceCost);
                System.out.println("Payment: " + paymentMethod + " | Date: " + paymentDate);
                System.out.println("Room charge: " + roomCharge);
                System.out.println("Service charge: " + serviceCharge);
                System.out.println("TOTAL BILL: " + totalBill);
                System.out.println("Rating: " + rating + "/5");
                System.out.println("Comment: " + comments);
                System.out.println("--------------------------------------------------");

                lkc.close();
            }
        }

