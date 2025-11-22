package ID_27226.Q8;

    public class Record extends Payment {
        private double totalFine;

        public Record(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate,
                      String libraryName, String location, String phoneNumber,
                      String sectionName, String sectionCode,
                      String title, String author, String ISBN,
                      String memberName, int memberId, String contactNumber,
                      java.time.LocalDate borrowDate, java.time.LocalDate returnDate,
                      double fineAmount, long daysLate,
                      java.time.LocalDate paymentDate, String paymentMode) throws libraryException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode,
                    title, author, ISBN, memberName, memberId, contactNumber, borrowDate, returnDate, fineAmount, daysLate, paymentDate, paymentMode);
            this.totalFine = calculateTotalFine();
            if (this.totalFine <= 0)
                throw new libraryException("Total fine must be greater than 0");
        }

        public double calculateTotalFine() {
            return getFineAmount()*getDaysLate(); // fineAmount * daysLate (inherited calculation)
        }

        public double getTotalFine() {
            return totalFine;
        }

        public void setTotalFine(double totalFine) {
            this.totalFine = totalFine;
        }
    }


