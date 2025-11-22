package ID_27226.Q9;

    public class Seat extends Passenger {
        private String seatNumber;
        private String seatType; // "Economy" or "Business"

        public Seat(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate,
                    String airlineName, String address, String contactEmail,
                    String flightNumber, String destination, java.time.LocalDateTime departureTime,
                    String passengerName, String passportNumber, String nationality,
                    String seatNumber, String seatType) throws airlineException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail,
                    flightNumber, destination, departureTime, passengerName, passportNumber, nationality);
            if (seatType == null || !(seatType.equalsIgnoreCase("Economy") || !seatType.equalsIgnoreCase("Business")))
                throw new airlineException("Seat type must be 'Economy' or 'Business'");
            if(seatNumber==null || !seatNumber.matches("^[a-zA-Z0-9]{3}$") || seatNumber.matches("^0+$"))
                throw new airlineException("Seat number must be a valid number");
            this.seatNumber = seatNumber;
            this.seatType = seatType;
        }

        public String getSeatNumber() {
            return seatNumber;
        }

        public void setSeatNumber(String seatNumber) {
            this.seatNumber = seatNumber;
        }

        public String getSeatType() {
            return seatType;
        }

        public void setSeatType(String seatType) {
            this.seatType = seatType;
        }
    }


