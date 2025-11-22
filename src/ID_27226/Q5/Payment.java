package ID_27226.Q5;

    public class Payment extends Charge {
        protected String paymentMode;
        protected String transactionId;

        public Payment(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate,
                       String companyName, String address, String phoneNumber,
                       String branchName, String locationCode,
                       String vehicleType, String registrationNumber, double dailyRate,
                       String customerName, String licenseNumber, String contactNumber,
                       java.time.LocalDate rentalDate, java.time.LocalDate returnDate, int rentalDays,
                       double rentalCharge, double penaltyCharge,
                       String paymentMode, String transactionId)
                throws vehicleRentalException {

            super(id, createdDate, updatedDate, companyName, address, phoneNumber,
                    branchName, locationCode,
                    vehicleType, registrationNumber, dailyRate,
                    customerName, licenseNumber, contactNumber,
                    rentalDate, returnDate, rentalDays,
                    rentalCharge, penaltyCharge);

            if (paymentMode.isEmpty() || !paymentMode.matches("^[a-zA-Z]*$") || transactionId.isEmpty() || !transactionId.matches("^[a-zA-Z0-9]*$"))
                throw new vehicleRentalException("Payment mode and transaction ID cannot be empty");

            this.paymentMode = paymentMode;
            this.transactionId = transactionId;
        }
    }


