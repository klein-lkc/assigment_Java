package ID_27226.Q6;

    import java.time.LocalDate;

    public class Deposit extends Transaction {
        private double depositAmount;
        private LocalDate depositDate;

        public Deposit(int id, LocalDate createdDate, LocalDate updatedDate,
                       String bankName, String branchCode, String address,
                       String accountNumber, String accountType, double balance,
                       String customerName, String email, String phoneNumber,
                       int transactionId, String transactionType, double amount,
                       double depositAmount, LocalDate depositDate) throws bankingException {

            super(id, createdDate, updatedDate, bankName, branchCode, address,
                    accountNumber, accountType, balance, customerName, email, phoneNumber,
                    transactionId, transactionType, amount);

            if (depositAmount <= 0)
                throw new bankingException("Deposit amount must be > 0");

            this.depositAmount = depositAmount;
            this.depositDate = depositDate;
        }
    }


