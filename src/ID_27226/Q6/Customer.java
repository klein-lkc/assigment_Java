package ID_27226.Q6;

    import java.time.LocalDate;

    public class Customer extends Account {
        private String customerName;
        private String email;
        private String phoneNumber;

        public Customer(int id, LocalDate createdDate, LocalDate updatedDate,
                        String bankName, String branchCode, String address,
                        String accountNumber, String accountType, double balance,
                        String customerName, String email, String phoneNumber) throws bankingException {

            super(id, createdDate, updatedDate, bankName, branchCode, address,
                    accountNumber, accountType, balance);

            if (!email.matches("^[A-Za-z0-9_.-]+@gmail\\.com$") || !customerName.matches("^[A-Za-z]*$"))
                throw new bankingException("Invalid email format");

            if (!phoneNumber.matches("^[0-9]{10}$") || !phoneNumber.startsWith("07"))
                throw new bankingException("Phone number must have 10 digits");

            this.customerName = customerName;
            this.email = email;
            this.phoneNumber = phoneNumber;
        }
    }


