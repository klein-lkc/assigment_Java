package ID_27226.Q9;

    import java.time.LocalDate;

    public class Payment extends Baggage {
        private LocalDate paymentDate;
        private String paymentMode;

        public Payment(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate,
                       String airlineName, String address, String contactEmail,
                       String flightNumber, String destination, java.time.LocalDateTime departureTime,
                       String passengerName, String passportNumber, String nationality,
                       String seatNumber, String seatType,
                       String ticketNumber, double price,
                       double baggageWeight, double baggageFee,
                       LocalDate paymentDate, String paymentMode) throws airlineException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail,
                    flightNumber, destination, departureTime, passengerName, passportNumber, nationality,
                    seatNumber, seatType, ticketNumber, price, baggageWeight, baggageFee);
            if (paymentMode == null || paymentMode.trim().isBlank() || !paymentMode.matches("^[a-zA-Z]+$"))
                throw new airlineException("Payment mode cannot be empty");
            this.paymentDate = paymentDate;
            this.paymentMode = paymentMode;
        }

        public LocalDate getPaymentDate() {
            return paymentDate;
        }

        public void setPaymentDate(LocalDate paymentDate) {
            this.paymentDate = paymentDate;
        }

        public String getPaymentMode() {
            return paymentMode;
        }

        public void setPaymentMode(String paymentMode) {
            this.paymentMode = paymentMode;
        }
    }

