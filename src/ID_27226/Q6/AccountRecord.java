package ID_27226.Q6;

public final class AccountRecord extends Payment {
    public AccountRecord(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate,
                         String bankName, String branchCode, String address,
                         String accountNumber, String accountType, double balance,
                         String customerName, String email, String phoneNumber,
                         int transactionId, String transactionType, double amount,
                         double loanAmount, double interestRate, int duration,
                         double paymentAmount, java.time.LocalDate paymentDate) throws bankingException {

        super(id, createdDate, updatedDate, bankName, branchCode, address,
                accountNumber, accountType, balance, customerName, email, phoneNumber,
                transactionId, transactionType, amount, loanAmount, interestRate, duration,
                paymentAmount, paymentDate);
    }
}


