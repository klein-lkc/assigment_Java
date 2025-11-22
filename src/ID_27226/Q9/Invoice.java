package ID_27226.Q9;

    public class Invoice extends Payment {
        private double totalFare;

        public Invoice(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate,
                       String airlineName, String address, String contactEmail,
                       String flightNumber, String destination, java.time.LocalDateTime departureTime,
                       String passengerName, String passportNumber, String nationality,
                       String seatNumber, String seatType,
                       String ticketNumber, double price,
                       double baggageWeight, double baggageFee,
                       java.time.LocalDate paymentDate, String paymentMode) throws airlineException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail,
                    flightNumber, destination, departureTime, passengerName, passportNumber, nationality,
                    seatNumber, seatType, ticketNumber, price, baggageWeight, baggageFee, paymentDate, paymentMode);
            this.totalFare = generateInvoice();
            if (this.totalFare <= 0) throw new airlineException("Total fare must be greater than 0");
        }

        // price + baggageFee
        public double generateInvoice() {
            return getBaggageFee() + getPrice();
        }
    }


