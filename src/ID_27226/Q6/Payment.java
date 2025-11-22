package ID_27226.Q6;

import java.time.LocalDate;

public class Payment extends Loan {
    private double paymentAmount;
    private LocalDate paymentDate;

    public Payment(int id, LocalDate createdDate, LocalDate updatedDate,
                   String bankName, String branchCode, String address,
                   String accountNumber, String accountType, double balance,
                   String customerName, String email, String phoneNumber,
                   int transactionId, String transactionType, double amount,
                   double loanAmount, double interestRate, int duration,
                   double paymentAmount, LocalDate paymentDate) throws bankingException {

        super(id, createdDate, updatedDate, bankName, branchCode, address,
                accountNumber, accountType, balance, customerName, email, phoneNumber,
                transactionId, transactionType, amount, loanAmount, interestRate, duration);

        if (paymentAmount <= 0)
            throw new bankingException("Payment amount must be > 0");

        this.paymentAmount = paymentAmount;
        this.paymentDate = paymentDate;
    }
}


