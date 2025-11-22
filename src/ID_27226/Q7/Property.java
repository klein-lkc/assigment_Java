package ID_27226.Q7;

    import java.time.LocalDate;

    public class Property extends Agent {
        private String propertyCode;
        private String propertyType;
        private double price;

        public Property(int id, LocalDate createdDate, LocalDate updatedDate,
                        String agencyName, String location, String phoneNumber,
                        String agentName, String email, String licenseNumber,
                        String propertyCode, String propertyType, double price) throws realEstateException {

            super(id, createdDate, updatedDate, agencyName, location, phoneNumber,
                    agentName, email, licenseNumber);

            if (price <= 0 || !propertyCode.matches("^[a-zA-Z0-9]*$") || !propertyType.matches("^[a-zA-Z]*$"))
                throw new realEstateException("Property price must be greater than 0");

            this.propertyCode = propertyCode;
            this.propertyType = propertyType;
            this.price = price;
        }
    }


