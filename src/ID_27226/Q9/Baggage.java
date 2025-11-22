package ID_27226.Q9;


    public class Baggage extends Ticket {
        protected double baggageWeight;
        protected double baggageFee;

        public Baggage(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate,
                       String airlineName, String address, String contactEmail,
                       String flightNumber, String destination, java.time.LocalDateTime departureTime,
                       String passengerName, String passportNumber, String nationality,
                       String seatNumber, String seatType,
                       String ticketNumber, double price,
                       double baggageWeight, double baggageFee) throws airlineException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail,
                    flightNumber, destination, departureTime, passengerName, passportNumber, nationality,
                    seatNumber, seatType, ticketNumber, price);
            if (baggageWeight < 0)
                throw new airlineException("Baggage weight cannot be negative");
            if (baggageFee < 0)
                throw new airlineException("Baggage fee cannot be negative");
            this.baggageWeight = baggageWeight;
            this.baggageFee = baggageFee;
        }

        public double getBaggageWeight() {
            return baggageWeight;
        }

        public void setBaggageWeight(double baggageWeight) {
            this.baggageWeight = baggageWeight;
        }

        public double getBaggageFee() {
            return baggageFee;
        }

        public void setBaggageFee(double baggageFee) {
            this.baggageFee = baggageFee;
        }
    }


