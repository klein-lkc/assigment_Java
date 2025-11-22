package ID_27226.Q9;

    public class Ticket extends Seat {
        private String ticketNumber;
        private double price;

        public Ticket(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate,
                      String airlineName, String address, String contactEmail,
                      String flightNumber, String destination, java.time.LocalDateTime departureTime,
                      String passengerName, String passportNumber, String nationality,
                      String seatNumber, String seatType,
                      String ticketNumber, double price) throws airlineException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail,
                    flightNumber, destination, departureTime, passengerName, passportNumber, nationality,
                    seatNumber, seatType);
            if (price <= 0)
                throw new airlineException("Ticket price must be greater than 0");
            if (ticketNumber == null || !ticketNumber.matches("^[0-9]{10}$") || ticketNumber.matches("^0+$"))
            this.ticketNumber = ticketNumber;
            this.price = price;
        }

        public String getTicketNumber() {
            return ticketNumber;
        }

        public void setTicketNumber(String ticketNumber) {
            this.ticketNumber = ticketNumber;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }


