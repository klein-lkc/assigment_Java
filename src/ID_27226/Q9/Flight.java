package ID_27226.Q9;

    import java.time.LocalDate;
    import java.time.LocalDateTime;

    public class Flight extends Airline {
        private String flightNumber;
        private String destination;
        private LocalDateTime departureTime;

        public Flight(int id, LocalDate createdDate, LocalDate updatedDate, String airlineName, String address, String contactEmail, String flightNumber, String destination, LocalDateTime departureTime) throws airlineException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail);
            if ( flightNumber.isEmpty() || !flightNumber.matches("^[a-zA-Z0-9]*$") ) {
                throw new airlineException("invalid flight number");
            }
            if (destination.isEmpty() || !destination.matches("^[a-zA-Z]*$") ) {
                throw new airlineException("invalid destination");
            }
            this.flightNumber = flightNumber;
            this.destination = destination;
            this.departureTime = departureTime;
        }

        public String getFlightNumber() {
            return flightNumber;
        }

        public void setFlightNumber(String flightNumber) {
            this.flightNumber = flightNumber;
        }

        public String getDestination() {
            return destination;
        }

        public void setDestination(String destination) {
            this.destination = destination;
        }

        public LocalDateTime getDepartureTime() {
            return departureTime;
        }

        public void setDepartureTime(LocalDateTime departureTime) {
            this.departureTime = departureTime;
        }
    }


