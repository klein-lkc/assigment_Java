package ID_27226.Q8;


    import java.time.LocalDate;

    public class Library extends Entity {
         String libraryName;
         String location;
         String phoneNumber;

        public Library(int id, LocalDate createdDate, LocalDate updatedDate,
                       String libraryName, String location, String phoneNumber) throws libraryException {
            super(id, createdDate, updatedDate);
            if (!phoneNumber.matches("^[0-9]{10}$") || !phoneNumber.startsWith("07"))
                throw new libraryException("Phone number must be exactly 10 digits");
            if (!location.matches("^[a-zA-Z]*$"))
                throw new libraryException("Invalid location");
            this.libraryName = libraryName;
            this.location = location;
            this.phoneNumber = phoneNumber;
        }

        public String getLibraryName() {
            return libraryName;
        }

        public void setLibraryName(String libraryName) {
            this.libraryName = libraryName;
        }

        public String getLocation() {
            return location;
        }

        public void setLocation(String location) {
            this.location = location;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public void setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
        }
    }


