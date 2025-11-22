package ID_27226.Q7;


    import java.time.LocalDate;

    public class Seller extends Property {
        private String sellerName;
        private String contactNumber;

        public Seller(int id, LocalDate createdDate, LocalDate updatedDate,
                      String agencyName, String location, String phoneNumber,
                      String agentName, String email, String licenseNumber,
                      String propertyCode, String propertyType, double price,
                      String sellerName, String contactNumber) throws realEstateException {

            super(id, createdDate, updatedDate, agencyName, location, phoneNumber,
                    agentName, email, licenseNumber,
                    propertyCode, propertyType, price);

            if (sellerName.isEmpty() && !sellerName.matches("^[a-zA-Z]*$") )
                throw new realEstateException("Seller name and contact number cannot be empty");
            if (!contactNumber.matches("^[0-9]{10}$") || !contactNumber.startsWith("07"))
                throw new realEstateException("Seller contact number must start with 07");

            this.sellerName = sellerName;
            this.contactNumber = contactNumber;
        }
    }


