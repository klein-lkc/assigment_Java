package ID_27226.Q8;

import java.time.LocalDate;
import java.util.Scanner;

        public class Main {
            public static void main(String[] args) throws libraryException {
                Scanner lkc = new Scanner(System.in);

                System.out.println("\nIf you enter an incorrect value, you will have to start over from the beginning, so be careful what you enter.");
                System.out.println("We'll show you at the end where you made the mistake.");
                System.out.println("best wishes\n");

                System.out.println("Enter entity id:");
                int id = lkc.nextInt();
                LocalDate createdDate = LocalDate.now();
                LocalDate updatedDate = LocalDate.now();
                lkc.nextLine();

                System.out.println("Library name:");
                String libraryName = lkc.nextLine();
                System.out.println("Location:");
                String location = lkc.nextLine();
                System.out.println("Phone (10 digits):");
                String phone = lkc.nextLine();

                System.out.println("Section name:");
                String sectionName = lkc.nextLine();
                System.out.println("Section code:");
                String sectionCode = lkc.nextLine();

                System.out.println("Book title:");
                String title = lkc.nextLine();
                System.out.println("Book author:");
                String author = lkc.nextLine();
                System.out.println("Book ISBN:");
                String isbn = lkc.nextLine();

                System.out.println("Member name:");
                String memberName = lkc.nextLine();
                System.out.println("Member id (int):");
                int memberId = lkc.nextInt();
                lkc.nextLine();
                System.out.println("Member contact:");
                String memberContact = lkc.nextLine();


                LocalDate borrowDate = LocalDate.now();
                LocalDate returnDate = LocalDate.now();

                System.out.println("Fine amount per day:");
                double fineAmount = lkc.nextDouble();

                long daysLate = Fine.computeDaysLate(returnDate, LocalDate.now());
                System.out.println("Days late (computed): " + daysLate);

                lkc.nextLine();

                LocalDate paymentDate = LocalDate.now();
                System.out.println("Payment mode:");
                String paymentMode = lkc.nextLine();

                LibraryRecord record = new LibraryRecord(
                        id, createdDate, updatedDate,
                        libraryName, location, phone,
                        sectionName, sectionCode,
                        title, author, isbn,
                        memberName, memberId, memberContact,
                        borrowDate, returnDate,
                        fineAmount, daysLate,
                        paymentDate, paymentMode
                );

                double totalFine = record.calculateTotalFine();
                System.out.println("OUTPUT Q8| ID:27227\n");
                System.out.println("---------------Library Management System -----------------");
                System.out.println("--------------------------------------------------");
                System.out.println("Library Summary");
                System.out.println("Member: " + memberName + " | Member ID: " + memberId);
                System.out.println("Book: " + title + " | ISBN: " + isbn);
                System.out.println("Borrow date: " + borrowDate + " | Return date: " + returnDate);
                System.out.println("Days late: " + daysLate);
                System.out.println("Fine per day: " + fineAmount);
                System.out.println("Total fine: " + totalFine);
                System.out.println("Payment mode: " + paymentMode + " | Payment date: " + paymentDate);
                System.out.println("--------------------------------------------------");


            }
        }


