package ID_27226.Q6;

    import java.time.LocalDate;

    public class Account extends Bank {
        private String accountNumber;
        private String accountType;
        private double balance;

        public Account(int id, LocalDate createdDate, LocalDate updatedDate,
                       String bankName, String branchCode, String address,
                       String accountNumber, String accountType, double balance) throws bankingException {

            super(id, createdDate, updatedDate, bankName, branchCode, address);

            if (balance < 0) {
                throw new bankingException("Balance cannot be negative");
            }

            if (!accountNumber.matches("^[0-9]{11}$")) {
                throw new bankingException("Invalid account number");
            }

            if (!(accountType.equalsIgnoreCase("checking")
                    || accountType.equalsIgnoreCase("savings")
                    || accountType.equalsIgnoreCase("money market account"))) {
                throw new bankingException("Invalid account type");
            }
            this.accountNumber = accountNumber;
            this.accountType = accountType;
            this.balance = balance;
        }
    }


