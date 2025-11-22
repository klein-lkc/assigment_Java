package ID_27226.Q6;

import java.time.LocalDate;

public class Withdrawal extends Transaction {
    private double withdrawalAmount;
    private LocalDate withdrawalDate;

    public Withdrawal(int id, LocalDate createdDate, LocalDate updatedDate,
                      String bankName, String branchCode, String address,
                      String accountNumber, String accountType, double balance,
                      String customerName, String email, String phoneNumber,
                      int transactionId, String transactionType, double amount,
                      double withdrawalAmount, LocalDate withdrawalDate) throws bankingException {

        super(id, createdDate, updatedDate, bankName, branchCode, address,
                accountNumber, accountType, balance, customerName, email, phoneNumber,
                transactionId, transactionType, amount);

        if (withdrawalAmount <= 0)
            throw new bankingException("Withdrawal amount must be > 0");

        this.withdrawalAmount = withdrawalAmount;
        this.withdrawalDate = withdrawalDate;
    }
}

