package ID_27226.Q9;

    import java.time.LocalDate;

    public class Airline extends Entity {
        private String airlineName;
        private String address;
        private String contactEmail;

        public Airline(int id, LocalDate createdDate, LocalDate updatedDate,
                       String airlineName, String address, String contactEmail) throws airlineException {
            super(id, createdDate, updatedDate);
            if (airlineName.isEmpty() || !contactEmail.matches("^[A-Za-z0-9_.-]+@gmail\\.com$")|| address.isEmpty() || contactEmail.isEmpty())
                throw new airlineException("Invalid airline contact email");
            this.airlineName = airlineName;
            this.address = address;
            this.contactEmail = contactEmail;
        }

        public String getAirlineName() {
            return airlineName;
        }

        public void setAirlineName(String airlineName) {
            this.airlineName = airlineName;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getContactEmail() {
            return contactEmail;
        }

        public void setContactEmail(String contactEmail) {
            this.contactEmail = contactEmail;
        }
    }


