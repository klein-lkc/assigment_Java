package ID_27226.Q9;


    public class Passenger extends Flight {
        private String passengerName;
        private String passportNumber;
        private String nationality;

        public Passenger(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate,
                         String airlineName, String address, String contactEmail,
                         String flightNumber, String destination, java.time.LocalDateTime departureTime,
                         String passengerName, String passportNumber, String nationality) throws airlineException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime);
            if (nationality.isEmpty())
                throw new airlineException("Passport number cannot be empty");
            if (passengerName == null && !passportNumber.matches("^[a-zA-Z0-9]*$]")|| passportNumber.matches("^0+$"))
                throw new airlineException("invalid passport number");
            this.passengerName = passengerName;
            this.passportNumber = passportNumber;
            this.nationality = nationality;
        }

        public String getPassengerName() {
            return passengerName;
        }

        public void setPassengerName(String passengerName) {
            this.passengerName = passengerName;
        }

        public String getPassportNumber() {
            return passportNumber;
        }

        public void setPassportNumber(String passportNumber) {
            this.passportNumber = passportNumber;
        }

        public String getNationality() {
            return nationality;
        }

        public void setNationality(String nationality) {
            this.nationality = nationality;
        }
    }


