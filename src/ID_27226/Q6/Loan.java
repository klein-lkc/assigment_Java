package ID_27226.Q6;

import java.time.LocalDate;

public class Loan extends Transaction {
    private double loanAmount;
    private double interestRate;
    private int duration;

    public Loan(int id, LocalDate createdDate, LocalDate updatedDate,
                String bankName, String branchCode, String address,
                String accountNumber, String accountType, double balance,
                String customerName, String email, String phoneNumber,
                int transactionId, String transactionType, double amount,
                double loanAmount, double interestRate, int duration) throws bankingException {

        super(id, createdDate, updatedDate, bankName, branchCode, address,
                accountNumber, accountType, balance, customerName, email, phoneNumber,
                transactionId, transactionType, amount);

        if (loanAmount <= 0 || interestRate <= 0 || duration <= 0)
            throw new bankingException("Loan values must be > 0");

        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.duration = duration;
    }

    public double calculateInterest() {
        return (loanAmount * interestRate * duration) / 100;
    }
}


