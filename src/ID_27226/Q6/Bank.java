package ID_27226.Q6;

    import java.time.LocalDate;

    public class Bank extends Entity {
        private String bankName;
        private String branchCode;
        private String address;

        public Bank(int id, LocalDate createdDate, LocalDate updatedDate,
                    String bankName, String branchCode, String address) throws bankingException {

            super(id, createdDate, updatedDate);

            if (branchCode.length() < 3)
                throw new bankingException("Branch code must have at least 3 characters");
            if (!bankName.matches("^[a-zA-Z]*$") || !address.matches("^[a-zA-Z]*$"))
                throw new bankingException("Invalid bank name");

            this.bankName = bankName;
            this.branchCode = branchCode;
            this.address = address;
        }
    }


