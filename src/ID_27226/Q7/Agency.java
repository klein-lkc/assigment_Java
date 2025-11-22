package ID_27226.Q7;

    import java.time.LocalDate;

    public class Agency extends Entity {
        private String agencyName;
        private String location;
        private String phoneNumber;

        public Agency(int id, LocalDate createdDate, LocalDate updatedDate,
                      String agencyName, String location, String phoneNumber) throws realEstateException {

            super(id, createdDate, updatedDate);

            if (!phoneNumber.matches("^[0-9]{10}$") || !phoneNumber.startsWith("07"))
                throw new realEstateException("Phone number must be 10 digits");
            if (!agencyName.matches("^[a-zA-Z]*$") || !location.matches("^[a-zA-Z]*$"))
                throw new realEstateException("Invalid agency name");

            this.agencyName = agencyName;
            this.location = location;
            this.phoneNumber = phoneNumber;
        }
    }


