package ID_27226.Q9;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

        public class Main {
            public static void main(String[] args) throws airlineException {
                Scanner lkc = new Scanner(System.in);

                System.out.println("If you enter an incorrect value, you will have to start over from the beginning, so be careful what you enter.");
                System.out.println("best wishes\n");

                System.out.println("Enter entity id:");
                int id = lkc.nextInt();
                LocalDate createdDate = LocalDate.now();
                LocalDate updatedDate = LocalDate.now();
                lkc.nextLine();

                System.out.println("Airline name:");
                String airlineName = lkc.nextLine();
                System.out.println("Address:");
                String address = lkc.nextLine();
                System.out.println("Contact email:");
                String contactEmail = lkc.nextLine();

                System.out.println("Flight number:");
                String flightNumber = lkc.nextLine();
                System.out.println("Destination:");
                String destination = lkc.nextLine();

                LocalDateTime departureTime = LocalDateTime.now();

                System.out.println("Passenger name:");
                String passengerName = lkc.nextLine();
                System.out.println("Passport number:");
                String passport = lkc.nextLine();
                System.out.println("Nationality:");
                String nationality = lkc.nextLine();

                System.out.println("Seat number:");
                String seatNumber = lkc.nextLine();
                System.out.println("Seat type (Economy/Business):");
                String seatType = lkc.nextLine();

                System.out.println("Ticket number:");
                String ticketNumber = lkc.nextLine();
                System.out.println("Ticket price:");
                double price = lkc.nextDouble();

                System.out.println("Baggage weight:");
                double baggageWeight = lkc.nextDouble();
                System.out.println("Baggage fee:");
                double baggageFee = lkc.nextDouble();
                lkc.nextLine();
                LocalDate paymentDate =LocalDate.now();

                System.out.println("Payment mode:");
                String paymentMode = lkc.nextLine();

                TicketRecord record = new TicketRecord(
                        id, createdDate, updatedDate,
                        airlineName, address, contactEmail,
                        flightNumber, destination, departureTime,
                        passengerName, passport, nationality,
                        seatNumber, seatType,
                        ticketNumber, price,
                        baggageWeight, baggageFee,
                        paymentDate, paymentMode
                );

                double totalFare = record.generateInvoice();

                System.out.println("OUTPUT Q9 | ID 27226\n");
                System.out.println("-------------- Airline Ticketing System-----------------------");
                System.out.println("--------------------------------------------------");
                System.out.println("Ticket Summary");
                System.out.println("Airline: " + airlineName + " | Flight: " + flightNumber);
                System.out.println("Passenger: " + passengerName + " | Passport: " + passport);
                System.out.println("Seat: " + seatNumber + " | Type: " + seatType);
                System.out.println("Ticket price: " + price + " | Baggage fee: " + baggageFee);
                System.out.println("Total fare: " + totalFare);
                System.out.println("Payment mode: " + paymentMode + " | Date: " + paymentDate);
                System.out.println("--------------------------------------------------");
                
            }
        }


