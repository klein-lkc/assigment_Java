package ID_27226.Q6;

    import java.time.LocalDate;

    public class Transaction extends Customer {
        private int transactionId;
        private String transactionType;
        private double amount;

        public Transaction(int id, LocalDate createdDate, LocalDate updatedDate,
                           String bankName, String branchCode, String address,
                           String accountNumber, String accountType, double balance,
                           String customerName, String email, String phoneNumber,
                           int transactionId, String transactionType, double amount) throws bankingException {

            super(id, createdDate, updatedDate, bankName, branchCode, address,
                    accountNumber, accountType, balance, customerName, email, phoneNumber);

            if (amount <= 0)
                throw new bankingException("Transaction amount must be > 0");
            if (!(transactionType.equalsIgnoreCase("deposit")
                    || transactionType.equalsIgnoreCase("withdraw")
                    || transactionType.equalsIgnoreCase("transfer")
                    || transactionType.equalsIgnoreCase("check amount"))) {
                throw new bankingException("Invalid transaction type");
            }

            this.transactionId = transactionId;
            this.transactionType = transactionType;
            this.amount = amount;
        }
    }


