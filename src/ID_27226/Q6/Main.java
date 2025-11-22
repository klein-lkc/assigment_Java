package ID_27226.Q6;

import java.time.LocalDate;
import java.util.Scanner;

        public class Main {
            public static void main(String[] args) throws bankingException {
                Scanner lkc = new Scanner(System.in);

                System.out.println("\nIf you enter an incorrect value, you will have to start over from the beginning, so be careful what you enter.");
                System.out.println("We'll show you at the end where you made the mistake.");
                System.out.println("best wishes\n");

                System.out.println("Enter entity id:");
                int id = lkc.nextInt();
                LocalDate createdDate = LocalDate.now();
                LocalDate updatedDate = LocalDate.now();
                lkc.nextLine();

                System.out.println("Bank name:");
                String bankName = lkc.nextLine();
                System.out.println("Branch code:");
                String branchCode = lkc.nextLine();
                System.out.println("Address:");
                String address = lkc.nextLine();

                System.out.println("Account number(= 11 digits):");
                String accountNumber = lkc.nextLine();
                System.out.println("Account type (Savings,Checking,Money market account):");
                String accountType = lkc.nextLine();
                System.out.println("Initial balance:");
                double balance = lkc.nextDouble();
                lkc.nextLine();

                System.out.println("Customer name:");
                String customerName = lkc.nextLine();
                System.out.println("Customer email:");
                String email = lkc.nextLine();
                System.out.println("Customer phone (10 digits):");
                String phone = lkc.nextLine();

                System.out.println("Transaction id:");
                int transactionId = lkc.nextInt();
                lkc.nextLine();
                System.out.println("Transaction type(deposit,withdraw,check amount or transfer):");
                String transactionType = lkc.nextLine();
                System.out.println("Amount:");
                double amount = lkc.nextDouble();

                System.out.println(" enter loan amount :");
                double loanAmount = lkc.nextDouble();
                System.out.println("Interest rate (annual %):");
                double interestRate = lkc.nextDouble();
                System.out.println("Duration (months):");
                int duration = lkc.nextInt();

                System.out.println("Payment amount (for loan payment, 0 if none):");
                double paymentAmount = lkc.nextDouble();

                AccountRecord record = new AccountRecord(
                        id, createdDate, updatedDate,
                        bankName, branchCode, address,
                        accountNumber, accountType, balance,
                        customerName, email, phone,
                        transactionId, transactionType, amount,
                        loanAmount, interestRate, duration,
                        paymentAmount, LocalDate.now()
                );

                double interest = record.calculateInterest();
                System.out.println("OUTPUT Q6| ID:27226\n");
                System.out.println("--------------Banking System ----------------");
                System.out.println("--------------------------------------------------");
                System.out.println("Banking Summary");
                System.out.println("Bank: " + bankName + " | Branch: " + branchCode);
                System.out.println("Customer: " + customerName + " | Account: " + accountNumber);
                System.out.println("Balance: " + balance);
                System.out.println("Loan amount: " + loanAmount);
                System.out.println("Interest (computed): " + interest);
                System.out.println("Payment made: " + paymentAmount);
                System.out.println("--------------------------------------------------");

            }
        }


