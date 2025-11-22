package ID_27226.Q7;

import java.time.LocalDate;

    public class Buyer extends Seller {
        protected String buyerName;
        protected String email;

        public Buyer(int id, LocalDate createdDate, LocalDate updatedDate,
                     String agencyName, String location, String phoneNumber,
                     String agentName, String agentEmail, String licenseNumber,
                     String propertyCode, String propertyType, double price,
                     String sellerName, String contactNumber,
                     String buyerName, String email) throws realEstateException {

            super(id, createdDate, updatedDate, agencyName, location, phoneNumber,
                    agentName, agentEmail, licenseNumber,
                    propertyCode, propertyType, price,
                    sellerName, contactNumber);

            if (!email.matches("^[A-Za-z0-9_.-]+@gmail\\.com$") || !buyerName.matches("^[A-Za-z ]*$"))
                throw new realEstateException("Invalid buyer email format");

            this.buyerName = buyerName;
            this.email = email;
        }
    }


