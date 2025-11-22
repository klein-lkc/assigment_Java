package ID_27226.Q7;

    import java.time.LocalDate;

    public class Payment extends Agreement {
        private double paymentAmount;
         LocalDate paymentDate;

        public Payment(int id, LocalDate createdDate, LocalDate updatedDate,
                       String agencyName, String location, String phoneNumber,
                       String agentName, String agentEmail, String licenseNumber,
                       String propertyCode, String propertyType, double price,
                       String sellerName, String contactNumber,
                       String buyerName, String buyerEmail,
                       LocalDate agreementDate, String terms,
                       double paymentAmount, LocalDate paymentDate) throws realEstateException {

            super(id, createdDate, updatedDate, agencyName, location, phoneNumber,
                    agentName, agentEmail, licenseNumber,
                    propertyCode, propertyType, price,
                    sellerName, contactNumber,
                    buyerName, buyerEmail,
                    agreementDate, terms);

            if (paymentAmount <= 0)
                throw new realEstateException("Payment amount must be greater than 0");

            this.paymentAmount = paymentAmount;
            this.paymentDate = paymentDate;
        }
    }


